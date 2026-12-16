import { registerPlugin } from "@capacitor/core";
export interface DayFlowNativePlugin { getInstalledApps():Promise<{apps:{packageName:string;label:string;icon?:string}[]}>; configureBlockedApps(options:{packages:string[];locked:boolean}):Promise<void>; setFocusActive(options:{active:boolean}):Promise<void>; schedulePrayerAlarms(options:{timestamps:number[]}):Promise<void>; openAccessibilitySettings():Promise<void>; }
export const Native=registerPlugin<DayFlowNativePlugin>("DayFlowNative");
export const isNative=()=>!!(window as any).Capacitor?.isNativePlatform?.();