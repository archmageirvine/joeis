package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317071 Number of n X 7 0..1 arrays with every element unequal to 1, 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317071 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317071() {
    super(7, false, 1, 2, 3, 4, 5, 6, 8);
  }
}
