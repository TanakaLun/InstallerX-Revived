# COUI preference Android source integration

Source: ../coui/coui-preference, from the same checkout as vendor/coui-ui (Apache-2.0). Includes the unmodified commonMain Kotlin sources; the Android source set only contains an upstream baseline profile.

Compile this module against the local :coui-ui project. The published 2.1.0 preference binary calls an older DropdownItem.copy signature, while the supplied UI source adds dismissOnClick, leadingContent and trailingContent parameters. Mixing them throws NoSuchMethodError when a spinner preference prepares its items, before the page can open. Compiling UI and preference together keeps their constructors, copy methods and composable calls aligned.
