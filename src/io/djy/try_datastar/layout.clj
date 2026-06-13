(ns io.djy.try-datastar.layout
  (:require
    [hiccup2.core :as h]
    [hiccup.page  :as p]))

(defn html
  [& content]
  (str (h/html content)))

(defn page
  [& content]
  (p/html5
    {:lang "en"}
    [:head
     [:meta {:charset "utf-8"}]
     [:title "Try Datastar"]
     [:script {:src "/js/datastar-1.0.2.js" :type "module"}]]
    [:body content]))
