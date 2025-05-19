package com.AeternaMemoria.Item;

import com.AeternaMemoria.User.User;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@AllArgsConstructor
@Getter
@Setter
public class Item {
    String name;
    int size;
    User owner;
    Type type;
}
