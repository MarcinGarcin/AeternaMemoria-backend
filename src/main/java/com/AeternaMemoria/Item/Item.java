package com.AeternaMemoria.Item;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@AllArgsConstructor
@Getter
@Setter
public class Item {
    String name;
    int size;
    String user;
    Type type;
    String path;
}
