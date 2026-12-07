package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298336 Number of n X 7 0..1 arrays with every element equal to 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298336 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298336() {
    super(7, true, 1, 2, 3, 4, 6);
  }
}
