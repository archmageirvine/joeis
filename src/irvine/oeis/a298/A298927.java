package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298927 Number of nX5 0..1 arrays with every element equal to 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298927 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298927() {
    super(5, true, 2, 3, 5, 7, 8);
  }
}
