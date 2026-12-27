import http from "node:http";

const PORT = 3000;

// 生成内联 SVG 首字母头像（离线可用）
const makeAvatar = (initials, bgColor) =>
  `data:image/svg+xml;utf8,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='40'><rect width='40' height='40' fill='%23${bgColor}'/><text x='20' y='21' dominant-baseline='middle' text-anchor='middle' fill='white' font-size='15' font-family='sans-serif'>${initials}</text></svg>`;

// 模拟数据库中的员工表数据
const empDatabase = [
  {
    id: 1,
    name: "Emily Carter",
    gender: 2,
    image: makeAvatar("EC", "4a90d9"),
    job: 1,
    entrydate: "2022-03-15",
    updatetime: "2026-12-20 14:30:22",
  },
  {
    id: 2,
    name: "James Miller",
    gender: 1,
    image: makeAvatar("JM", "50a875"),
    job: 2,
    entrydate: "2021-09-01",
    updatetime: "2026-12-21 09:15:40",
  },
  {
    id: 3,
    name: "Sophia Brooks",
    gender: 2,
    image: makeAvatar("SB", "e07a5f"),
    job: 4,
    entrydate: "2020-05-12",
    updatetime: "2026-12-21 18:05:11",
  },
  {
    id: 4,
    name: "Liam Anderson",
    gender: 1,
    image: makeAvatar("LA", "8e6bbf"),
    job: 3,
    entrydate: "2023-01-10",
    updatetime: "2026-12-22 10:20:05",
  },
  {
    id: 5,
    name: "Olivia Davis",
    gender: 2,
    image: makeAvatar("OD", "d9822b"),
    job: 5,
    entrydate: "2024-06-01",
    updatetime: "2026-12-26 16:45:00",
  },
];

const server = http.createServer((req, res) => {
  // 允许前端页面（如 Live Server 5500 端口）跨域访问本接口
  res.setHeader("Access-Control-Allow-Origin", "*");
  res.setHeader("Content-Type", "application/json; charset=utf-8");

  const url = new URL(req.url, `http://localhost:${PORT}`);

  // GET /emps?name=...&gender=...&job=...
  if (req.method === "GET" && url.pathname === "/emps") {
    const name = (url.searchParams.get("name") || "").trim().toLowerCase();
    const gender = url.searchParams.get("gender") || "";
    const job = url.searchParams.get("job") || "";

    const result = empDatabase.filter((emp) => {
      const matchName = !name || emp.name.toLowerCase().includes(name);
      const matchGender = !gender || String(emp.gender) === gender;
      const matchJob = !job || String(emp.job) === job;
      return matchName && matchGender && matchJob;
    });

    console.log(`[GET] ${req.url} -> 命中 ${result.length} 条`);
    res.end(JSON.stringify({ code: 1, msg: "success", data: result }));
    return;
  }

  res.statusCode = 404;
  res.end(JSON.stringify({ code: 0, msg: "Not Found", data: null }));
});

server.listen(PORT, () => {
  console.log(`Mock 后端已启动: http://localhost:${PORT}/emps`);
});
