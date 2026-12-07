package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297950 Number of n X 7 0..1 arrays with every element equal to 1, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297950 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297950() {
    super(7, true, 1, 2, 3, 5);
  }
}
