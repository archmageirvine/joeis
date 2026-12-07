package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298293 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298293 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298293() {
    super(7, true, 0, 1, 2, 4, 6);
  }
}
