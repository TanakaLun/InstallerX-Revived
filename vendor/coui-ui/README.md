# COUI UI Android source integration

Source: ../coui, COUI 2.1.0 (Apache-2.0). Only commonMain and androidMain UI sources are included; core, squircle, preference, blur and icons remain published 2.1.0 artifacts.

The published UI artifact references MaterialKolor 5's scheme.DynamicScheme. InstallerX and Miuix rc06 resolve MaterialKolor 6, which moved it to dynamiccolor.DynamicScheme. This module recompiles the original COUI components with that import adapted. The published UI dependency is removed from transitive metadata to avoid duplicate classes.
