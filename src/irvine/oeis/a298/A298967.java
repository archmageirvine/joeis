package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298967 Number of n X 5 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298967 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298967() {
    super(5, true, 0, 1, 2, 3, 4, 5);
  }
}
