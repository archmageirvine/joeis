package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298150 Number of nX4 0..1 arrays with every element equal to 0, 1, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298150 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298150() {
    super(4, true, 0, 1, 3, 4, 5, 8);
  }
}
