package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298218 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298218 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298218() {
    super(5, true, 0, 1, 2, 4, 5);
  }
}
