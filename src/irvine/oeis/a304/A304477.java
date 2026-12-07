package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304477 Number of n X 6 0..1 arrays with every element unequal to 0, 1, 2, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304477 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304477() {
    super(6, false, 0, 1, 2, 4, 6);
  }
}
