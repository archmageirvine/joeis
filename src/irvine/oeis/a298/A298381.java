package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298381 Number of nX7 0..1 arrays with every element equal to 0, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298381 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298381() {
    super(7, true, 0, 2, 3, 5, 6);
  }
}
