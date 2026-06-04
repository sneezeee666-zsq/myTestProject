package com.nuist.test2BST;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BSTNode<E extends Comparable<E>>{
    E value;
    BSTNode<E> left;
    BSTNode<E> right;

    public BSTNode(E e) {
        value = e;
    }

    public void insert(E e){
        //递归
        if(value== null){
            value = e;
        }else {
            if(e.compareTo(value) < 0){
                if(left == null){
                    left = new BSTNode<E>(e);
                }else{
                    left.insert(e);
                }
            }else{
                if(right == null){
                    right = new BSTNode<E>(e);
                }else{
                    right.insert(e);
                }
            }
        }

    }
    public void midOrderPrint(){
        if(left != null){
            left.midOrderPrint();
        }
        System.out.print(value+" ");
        if(right != null){
            right.midOrderPrint();
        }
    }


}
