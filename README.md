# com.github.wsgtcyx/destiny-matrix-energy

Pure Clojure library that calculates Destiny Matrix values (points, purposes, chakra “heart chart” energy/physics/emotions, and year-cycle values) from a birth date.

This is a direct port of the calculation logic used in this repo’s website (`src/code.js` + `src/script_2025.js`).

## Install (deps.edn)

After publishing to Clojars:

```clojure
com.github.wsgtcyx/destiny-matrix-energy {:mvn/version "0.1.0"}
```

## Usage

```clojure
(require '[com.github.wsgtcyx.destiny-matrix.energy :as dm])

(dm/calculate "1990-12-31")
;; =>
;; {:base {:apoint 4 :bpoint 12 :cpoint 19}
;;  :points {...}
;;  :purposes {...}
;;  :chart-heart {...}
;;  :years {...}}
```

## Build

```sh
clj -T:build jar
```

## Publish to Clojars

1. Create a standalone git repository for this folder (recommended) and push to GitHub.
2. Ensure `build.clj` `:url` is set to your desired homepage (e.g. `https://destiny-matrix.cc/id/`).
3. Set credentials (Clojars username + token as password):
   - `CLOJARS_USERNAME`
   - `CLOJARS_PASSWORD`
4. Deploy:

```sh
clj -T:build deploy
```

## License

MIT (see `LICENSE`).
