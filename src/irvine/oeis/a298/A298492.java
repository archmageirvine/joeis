package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298492 Number of n X 6 0..1 arrays with every element equal to 0, 1, 2, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298492 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298492() {
    super(6, true, 0, 1, 2, 4, 7);
  }
}
