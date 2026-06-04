package com.nuist.test2BST;

public class BSTTest {
    public static void main(String[] args) {
        BSTNode<Integer> bst = new BSTNode<>();
        int[] nums = {5,3,6,8,4,2};
        for (int num : nums) {
            bst.insert(num);
        }
        bst.midOrderPrint();
    }
}
