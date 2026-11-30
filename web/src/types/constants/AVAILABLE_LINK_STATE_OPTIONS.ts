export const AVAILABLE_LINK_STATE_OPTIONS = [
    'ONLINE', // signal_cellular_4_bar
    'OFFLINE', // signal_cellular_off
    'UNKNOWN', // signal_cellular_connected_no_internet_4_bar
    'TEMP_UNKNOWN', // signal_cellular_connected_no_internet_0_bar
] as const