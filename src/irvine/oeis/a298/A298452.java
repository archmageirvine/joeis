package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298452 Number of nX6 0..1 arrays with every element equal to 1, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298452 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298452() {
    super(6, true, 1, 3, 4, 5, 6);
  }
}
