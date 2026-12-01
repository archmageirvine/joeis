package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298774 Number of nX7 0..1 arrays with every element equal to 1, 2, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298774 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298774() {
    super(7, true, 1, 2, 4, 5, 8);
  }
}
