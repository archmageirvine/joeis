package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297913 Number of nX6 0..1 arrays with every element equal to 0, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297913 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297913() {
    super(6, true, 0, 2, 3, 4);
  }
}
