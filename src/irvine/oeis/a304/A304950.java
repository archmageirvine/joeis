package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304950 Number of n X 6 0..1 arrays with every element unequal to 0, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304950 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304950() {
    super(6, false, 0, 2, 3, 5, 7);
  }
}
