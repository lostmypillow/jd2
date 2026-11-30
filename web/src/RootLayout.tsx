import { Outlet, useNavigate, useRouterState } from "@tanstack/react-router";

const NAV_ITEMS = [
  // {
  //   label: "Home",
  //   to: "/",
  //   icon: "home",
  // },
    {
        label: "Downloads",
        to: "/downloads",
        icon: "downloading",
    },
  {
    label: "Add",
    to: "/add",
    icon: "add",
  },
    {
        label: "Collector",
        to: "/collector",
        icon: "playlist_add_check",
    },

  // {
  //   label: "Settings",
  //   to: "/settings",
  //   icon: "settings",
  // },
] as const;

export function RootLayout() {
  const pathname = useRouterState({ select: (s) => s.location.pathname });
  const navigate = useNavigate();

  return (
    <div style={{ display: "flex", flexDirection: "column", height: "100dvh" }}>
      <div className="tabs left-align m l" style={{ flexShrink: 0 }}>
        {NAV_ITEMS.map((item) => (
          <a
            key={item.to}
            href={item.to}
            className={pathname === item.to ? "active" : undefined}
            onClick={(e) => {
              e.preventDefault();
              navigate({ to: item.to });
            }}
          >
            {item.label}
          </a>
        ))}
      </div>

      <div
        style={{
          flex: 1,
          minHeight: 0,
          padding: "1rem",
          overflowX: "hidden",
          overflowY: "auto",
        }}
      >
        <Outlet />
      </div>

      <nav className="bottom s" style={{ flexShrink: 0 }}>
        {NAV_ITEMS.map((item) => (
          <a
            key={item.to}
            href={item.to}
            className={pathname === item.to ? "active" : undefined}
            onClick={(e) => {
              e.preventDefault();
              navigate({ to: item.to });
            }}
          >
            <i>{item.icon}</i>
            <span>{item.label}</span>
          </a>
        ))}
      </nav>
    </div>
  );
}
