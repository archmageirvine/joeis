package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298286 Number of n X 7 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298286 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298286() {
    super(7, true, 0, 1, 2, 3, 6);
  }
}
