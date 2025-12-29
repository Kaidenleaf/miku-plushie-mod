{
  description = "Entorno de desarrollo para Plugins de Minecraft";

  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
    utils.url = "github:numtide/flake-utils";
  };

  outputs = { self, nixpkgs, utils }:
    utils.lib.eachDefaultSystem (system:
      let
        pkgs = import nixpkgs { inherit system; };
        # Puedes cambiar jdk21 por jdk17 si trabajas en versiones antiguas
        java = pkgs.jdk21; 
      in
      {
        devShells.default = pkgs.mkShell {
          buildInputs = with pkgs; [
            java
            gradle    # O pkgs.gradle si prefieres Gradle
            git
          ];

          NIX_LD_LIBRARY_PATH = pkgs.lib.makeLibraryPath [
            pkgs.stdenv.cc.cc
            pkgs.openssl
          ];
          NIX_LD = pkgs.lib.fileContents "${pkgs.stdenv.cc}/nix-support/dynamic-linker";

          shellHook = ''
            export JAVA_HOME="${java.home}"
            export PATH="${java}/bin:$PATH"
            echo "🛠️ Entorno de Plugins Minecraft listo (Java 21)"
          '';
        };
      });
}