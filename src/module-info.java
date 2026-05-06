

module Project {
   requires javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.media;
    requires javafx.swing;
    requires javafx.web;
    requires javafx.swt;
    requires jdk.jsobject;
    requires jfx.incubator.input;
    requires jfx.incubator.richtext;
    
    
    opens project to javafx.graphics;
}
