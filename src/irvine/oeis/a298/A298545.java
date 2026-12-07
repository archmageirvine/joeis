package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298545 Number of nX6 0..1 arrays with every element equal to 1, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298545 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298545() {
    super(6, true, 1, 2, 3, 4, 7);
  }
}
