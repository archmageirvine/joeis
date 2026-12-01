package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304667 Number of n X 6 0..1 arrays with every element unequal to 0, 1, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304667 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304667() {
    super(6, false, 0, 1, 3, 5, 6);
  }
}
