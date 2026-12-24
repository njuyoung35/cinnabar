default:
    @just --list

# Install declared development tools.
setup:
    mise install

# Inspect the development environment.
doctor:
    git --version
    mise --version
    @mise ls --project --no-header
    @if [ -n "$(mise ls --project --missing --no-header)" ]; then \
        echo "Missing or mismatched project tools:"; \
        mise ls --project --missing --no-header; \
        exit 1; \
    fi
    mise exec -- just --version
    mise exec -- gh --version
    mise exec -- actionlint --version
    mise exec -- java -version
    mise exec -- clojure -Sdescribe

# Run repository verification.
check:
    just --fmt --check
    actionlint
    just test

# Run the Clojure tests.
test:
    clojure -M:test

# Run the smallest Cinnabar entry point.
run:
    clojure -M -m cinnabar.core

# Start a Clojure REPL with the project paths.
repl:
    clojure -M

# Show the current repository state.
status:
    git status --short --branch
