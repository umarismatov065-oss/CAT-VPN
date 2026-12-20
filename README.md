# CAT VPN — Android WireGuard scaffold (0.3.0)

This is an Android Studio source project for the CAT VPN prototype.

## Included
- Black / cyan CAT VPN starter screen.
- Android app module.
- Official WireGuard Android tunnel library dependency from Maven Central:
  `com.wireguard.android:tunnel:1.0.20260102`
- Java 17 compatibility and core library desugaring.

## Important status
This project is **not a working VPN client yet**. The app deliberately does not show a fake connected state and does not start a tunnel. The WireGuard library dependency is present, but tunnel lifecycle, Android VPN permission flow, secure configuration import/storage, and connection-state reporting still need implementation and testing.

A real connection requires a valid WireGuard configuration from a server you own or are explicitly authorized to use. Do not use random public configs or another provider's credentials. Never commit private keys or `.conf` files to source control.

## Build
1. Install Android Studio on a computer.
2. Open this folder as an existing project.
3. Allow Gradle to sync (internet is needed to fetch dependencies).
4. Build > Make Project.
5. Connect the TECNO POVA 7 Neo with USB debugging enabled to install a debug build.

No APK is included in this archive.

## Next engineering tasks
1. Implement a `Tunnel` and backend using the official WireGuard tunnel API.
2. Request Android VPN consent with the platform VPN permission flow.
3. Import a valid config securely; keep private keys out of logs/backups.
4. Add connection state/error handling, DNS and IPv6 leak checks, and kill-switch behavior.
5. Test on the target phone across Wi-Fi/mobile-data transitions.

## Commercial note
Do not sell access to third-party free VPN servers without written authorization. The proposed 300 RUB/month plan requires lawful server capacity, support, privacy terms, and payment handling. The earlier 3-day trial and manual-only payment idea is not implemented here.
