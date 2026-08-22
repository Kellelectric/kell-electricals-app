import type {
  ButtonHTMLAttributes,
  CSSProperties,
  InputHTMLAttributes,
  ReactNode,
  TextareaHTMLAttributes,
} from "react";

export function Screen({
  children,
  scrollable = false,
  centered = false,
  className = "",
}: {
  children: ReactNode;
  scrollable?: boolean;
  centered?: boolean;
  className?: string;
}) {
  const classes = [
    "kell-screen",
    scrollable ? "is-scrollable" : "",
    centered ? "is-centered" : "",
    className,
  ]
    .filter(Boolean)
    .join(" ");
  return <div className={classes}>{children}</div>;
}

export function Eyebrow({ children, style }: { children: ReactNode; style?: CSSProperties }) {
  return <p className="kell-eyebrow" style={style}>{children}</p>;
}

export function Corner({ children, style }: { children: ReactNode; style?: CSSProperties }) {
  return (
    <span className="kell-corner" style={style}>
      {children}
    </span>
  );
}

export function Note({ children, style }: { children: ReactNode; style?: CSSProperties }) {
  return (
    <p className="kell-note" style={style}>
      {children}
    </p>
  );
}

type ButtonVariant = "primary" | "secondary" | "ghost";

export function Button({
  children,
  variant = "primary",
  block = false,
  className = "",
  ...rest
}: {
  children: ReactNode;
  variant?: ButtonVariant;
  block?: boolean;
} & ButtonHTMLAttributes<HTMLButtonElement>) {
  const classes = ["btn", `btn-${variant}`, block ? "btn-block" : "", className]
    .filter(Boolean)
    .join(" ");
  return (
    <button className={classes} {...rest}>
      {children}
    </button>
  );
}

export function LinkButton({
  children,
  variant = "primary",
  href,
}: {
  children: ReactNode;
  variant?: ButtonVariant;
  href: string;
}) {
  return (
    <a className={`btn btn-${variant}`} href={href}>
      {children}
    </a>
  );
}

export function TextField({
  label,
  className = "",
  wrapperStyle,
  ...rest
}: {
  label: string;
  wrapperStyle?: CSSProperties;
} & InputHTMLAttributes<HTMLInputElement>) {
  return (
    <div className={`field ${className}`} style={wrapperStyle}>
      <label>{label}</label>
      <input className="input" {...rest} />
    </div>
  );
}

export function TextAreaField({
  label,
  className = "",
  wrapperStyle,
  ...rest
}: {
  label: string;
  wrapperStyle?: CSSProperties;
} & TextareaHTMLAttributes<HTMLTextAreaElement>) {
  return (
    <div className={`field ${className}`} style={wrapperStyle}>
      <label>{label}</label>
      <textarea className="input" {...rest} />
    </div>
  );
}

export function Card({
  children,
  row = false,
  accent = false,
  className = "",
  style,
  onClick,
}: {
  children: ReactNode;
  row?: boolean;
  accent?: boolean;
  className?: string;
  style?: CSSProperties;
  onClick?: () => void;
}) {
  const classes = ["card", row ? "card-row" : "", className].filter(Boolean).join(" ");
  return (
    <div
      className={classes}
      style={{ ...(accent ? { borderColor: "var(--color-accent)" } : undefined), ...style }}
      onClick={onClick}
      role={onClick ? "button" : undefined}
      tabIndex={onClick ? 0 : undefined}
    >
      {children}
    </div>
  );
}

export function CardKicker({ children }: { children: ReactNode }) {
  return <span className="card-kicker">{children}</span>;
}

export function Tag({
  children,
  variant = "outline",
}: {
  children: ReactNode;
  variant?: "outline" | "accent";
}) {
  return <span className={`tag tag-${variant}`}>{children}</span>;
}

export function IconBadge({ children, size = 44 }: { children: ReactNode; size?: number }) {
  return (
    <span
      className="kell-icon-badge"
      style={{ width: size, height: size, fontSize: size >= 40 ? 18 : 12 }}
    >
      {children}
    </span>
  );
}

export function Avatar({ size = 44 }: { size?: number }) {
  return (
    <span className="kell-avatar" style={{ width: size, height: size }}>
      Photo
    </span>
  );
}

export function RoleCard({
  initial,
  title,
  subtitle,
  onClick,
}: {
  initial: string;
  title: string;
  subtitle: string;
  onClick: () => void;
}) {
  return (
    <button className="kell-role-card" onClick={onClick}>
      <IconBadge size={44}>{initial}</IconBadge>
      <span>
        <span style={{ display: "block", fontFamily: "var(--font-heading)", fontWeight: 600, fontSize: 17 }}>
          {title}
        </span>
        <span className="kell-muted-60" style={{ display: "block", fontSize: 12 }}>
          {subtitle}
        </span>
      </span>
    </button>
  );
}

export function OtpBoxes({ digits, activeIndex }: { digits: (string | null)[]; activeIndex: number }) {
  return (
    <div className="kell-otp">
      {digits.map((digit, i) => (
        <div key={i} className={`kell-otp-box ${i === activeIndex ? "is-active" : ""}`}>
          {digit ?? ""}
        </div>
      ))}
    </div>
  );
}

export function SegOption({
  children,
  selected,
  onClick,
}: {
  children: ReactNode;
  selected: boolean;
  onClick?: () => void;
}) {
  return (
    <button className={`kell-seg-option ${selected ? "is-selected" : ""}`} onClick={onClick} type="button">
      {children}
    </button>
  );
}
