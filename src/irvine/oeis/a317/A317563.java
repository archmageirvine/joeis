package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317563 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317563 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317563() {
    super(6, false, 0, 1, 2, 3, 4, 5, 7, 8);
  }
}
