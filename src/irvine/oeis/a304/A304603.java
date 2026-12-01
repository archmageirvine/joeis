package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304603 Number of n X 7 0..1 arrays with every element unequal to 0, 1, 2, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304603 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304603() {
    super(7, false, 0, 1, 2, 5, 6);
  }
}
