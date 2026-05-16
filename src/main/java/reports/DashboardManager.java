package reports;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class DashboardManager {
    private DashboardManager() {
    }

    public static void writeDashboard(int passed, int failed, int skipped, String reportPath) {
        int total = passed + failed + skipped;
        int passPercent = total == 0 ? 0 : (int) Math.round((passed * 100.0) / total);
        String html = """
                <!doctype html>
                <html lang="en">
                <head>
                  <meta charset="utf-8">
                  <meta name="viewport" content="width=device-width, initial-scale=1">
                  <title>CuraHealth Automation Dashboard</title>
                  <style>
                    body { margin:0; font-family: Inter, Segoe UI, Arial, sans-serif; color:#f8fafc; background:linear-gradient(135deg,#141e30,#243b55); }
                    main { max-width:1100px; margin:0 auto; padding:36px 20px; }
                    h1 { font-size:34px; margin:0 0 8px; letter-spacing:0; }
                    .sub { color:#cbd5e1; margin-bottom:28px; }
                    .grid { display:grid; grid-template-columns:repeat(auto-fit,minmax(210px,1fr)); gap:18px; }
                    .card { border:1px solid rgba(255,255,255,.18); background:rgba(255,255,255,.10); backdrop-filter:blur(14px); border-radius:14px; padding:22px; box-shadow:0 18px 50px rgba(0,0,0,.25); }
                    .label { color:#cbd5e1; font-size:13px; text-transform:uppercase; letter-spacing:.08em; }
                    .value { font-size:44px; font-weight:800; margin-top:8px; }
                    .pass { color:#34d399; } .fail { color:#fb7185; } .skip { color:#fbbf24; }
                    .bar { height:16px; border-radius:999px; background:rgba(255,255,255,.16); overflow:hidden; margin-top:18px; }
                    .fill { height:100%%; width:%s%%; background:linear-gradient(90deg,#34d399,#38bdf8); animation:grow .9s ease-out; }
                    a { color:#7dd3fc; }
                    @keyframes grow { from { width:0; } to { width:%s%%; } }
                  </style>
                </head>
                <body>
                  <main>
                    <h1>CuraHealth Automation Dashboard</h1>
                    <div class="sub">Premium execution summary generated after TestNG completion.</div>
                    <section class="grid">
                      <div class="card"><div class="label">Total Tests</div><div class="value">%s</div></div>
                      <div class="card"><div class="label">Passed</div><div class="value pass">%s</div></div>
                      <div class="card"><div class="label">Failed</div><div class="value fail">%s</div></div>
                      <div class="card"><div class="label">Skipped</div><div class="value skip">%s</div></div>
                    </section>
                    <section class="card" style="margin-top:18px">
                      <div class="label">Pass Rate</div>
                      <div class="value">%s%%</div>
                      <div class="bar"><div class="fill"></div></div>
                      <p class="sub">Detailed Extent report: <a href="%s">%s</a></p>
                    </section>
                  </main>
                </body>
                </html>
                """.formatted(passPercent, passPercent, total, passed, failed, skipped, passPercent, reportPath, reportPath);
        try {
            Files.createDirectories(Path.of("reports"));
            Files.writeString(Path.of("reports", "custom-dashboard.html"), html);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to write custom dashboard", exception);
        }
    }
}
