package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298553 Number of nX7 0..1 arrays with every element equal to 0, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298553 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298553() {
    super(7, true, 0, 2, 3, 5, 7);
  }
}
