export function formatBytes(bytes: number, { binary = false, decimals = 1 } = {}) {
    if (!Number.isFinite(bytes)) return "";
    if (bytes === 0) return "0 B";

    const base = binary ? 1024 : 1000;
    const units = binary
        ? ["B", "KiB", "MiB", "GiB", "TiB", "PiB"]
        : ["B", "KB", "MB", "GB", "TB", "PB"];

    const negative = bytes < 0;
    const absBytes = Math.abs(bytes);
    const index = Math.min(
        Math.floor(Math.log(absBytes) / Math.log(base)),
        units.length - 1
    );

    const value = absBytes / Math.pow(base, index);
    const formatted = Number(value.toFixed(decimals)); // trims trailing ".0"

    return `${negative ? "-" : ""}${formatted} ${units[index]}`;
}