package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298955 Number of nX6 0..1 arrays with every element equal to 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298955 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298955() {
    super(6, true, 3, 4, 5, 7, 8);
  }
}
