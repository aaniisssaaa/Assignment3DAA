import java.io.*;
import java.util.*;

public class JsonGraphReader {
    // Very small JSON parser tailored to expected template:
    // { "vertices": N, "edges": [ {"u":0,"v":1,"w":10}, ... ] }
    public static Graph read(File f) throws IOException {
        String s = new String(java.nio.file.Files.readAllBytes(f.toPath()));
        s = s.replaceAll("\\s+", "");
        int vi = s.indexOf("\"vertices\":");
        if (vi < 0) throw new IOException("vertices not found");
        int start = vi + 11;
        int comma = s.indexOf(',', start);
        int brace = s.indexOf('}', start);
        int end = comma > 0 ? Math.min(comma, brace) : brace;
        int n = Integer.parseInt(s.substring(start, end));
        Graph g = new Graph(n);

        int edgesIdx = s.indexOf("\"edges\":[");
        if (edgesIdx < 0) return g;
        int pos = edgesIdx + 9;
        while (true) {
            int obj = s.indexOf('{', pos);
            if (obj < 0) break;
            int objEnd = s.indexOf('}', obj);
            String part = s.substring(obj + 1, objEnd);
            Map<String,String> map = new HashMap<>();
            for (String kv : part.split(",")) {
                String[] sp = kv.split(":", 2);
                if (sp.length != 2) continue;
                String key = sp[0].replaceAll("\"","").trim();
                String val = sp[1].replaceAll("\"","").trim();
                map.put(key, val);
            }
            // Support both formats: "u"/"v"/"w" and "from"/"to"/"weight"
            String uStr = map.get("u") != null ? map.get("u") : map.get("from");
            String vStr = map.get("v") != null ? map.get("v") : map.get("to");  
            String wStr = map.get("w") != null ? map.get("w") : map.get("weight");
            
            if (uStr == null || vStr == null || wStr == null) {
                continue; // Skip invalid entries
            }
            
            int u = Integer.parseInt(uStr);
            int v = Integer.parseInt(vStr);
            long w = Long.parseLong(wStr);
            g.addEdge(u,v,w);
            pos = objEnd + 1;
        }
        return g;
    }
}
