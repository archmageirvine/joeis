package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297904 Number of nX5 0..1 arrays with every element equal to 0, 1, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297904 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297904() {
    super(5, true, 0, 1, 3, 4);
  }
}
