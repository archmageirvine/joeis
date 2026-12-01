package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304346 Number of n X 7 0..1 arrays with every element unequal to 0, 1, 2, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304346 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304346() {
    super(7, false, 0, 1, 2, 4, 5);
  }
}
