package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298279 Number of nX7 0..1 arrays with every element equal to 1, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298279 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298279() {
    super(7, true, 1, 2, 3, 4, 5);
  }
}
