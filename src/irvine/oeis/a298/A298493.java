package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298493 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298493 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298493() {
    super(7, true, 0, 1, 2, 4, 7);
  }
}
