---
description: Install Java 17 compatible JDK
---

1. Open a terminal as Administrator (optional but recommended for system-wide install).
2. Run the following command to install Eclipse Adoptium Temurin JDK 17:

```powershell
winget install -e --id EclipseAdoptium.Temurin.17
```

3. Restart your terminal or editor to ensure the environment variables are updated.
4. Verify the installation:

```powershell
java -version
```
