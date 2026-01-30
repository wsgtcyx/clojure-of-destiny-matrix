(ns build
  (:require [clojure.tools.build.api :as b]
            [deps-deploy.deps-deploy :as dd]))

(def lib 'com.github.wsgtcyx/destiny-matrix-energy)
(def version "0.1.0")
(def class-dir "target/classes")
(def basis (b/create-basis {:project "deps.edn"}))
(def jar-file (format "target/%s-%s.jar" (name lib) version))

(defn clean [_]
  (b/delete {:path "target"}))

(defn jar [_]
  (clean nil)
  (b/write-pom {:class-dir class-dir
                :lib lib
                :version version
                :basis basis
                :src-dirs ["src"]
                :pom-data [[:description "Destiny Matrix energy/points calculator"]
                           [:url "https://destiny-matrix.cc/id/"]
                           [:scm
                            [:url "https://github.com/wsgtcyx/clojure-of-destiny-matrix"]
                            [:connection "scm:git:https://github.com/wsgtcyx/clojure-of-destiny-matrix.git"]
                            [:developerConnection "scm:git:ssh://git@github.com:wsgtcyx/clojure-of-destiny-matrix.git"]]
                           [:licenses
                            [:license
                             [:name "MIT"]
                             [:url "https://opensource.org/licenses/MIT"]]]]})
  (b/copy-dir {:src-dirs ["src" "resources"]
               :target-dir class-dir})
  (b/jar {:class-dir class-dir
          :jar-file jar-file})
  {:jar jar-file})

(defn deploy [_]
  (jar nil)
  (dd/deploy {:installer :remote
              :artifact jar-file
              :pom-file (b/pom-path {:class-dir class-dir
                                     :lib lib})}))
