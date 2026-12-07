package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297906 Number of n X 7 0..1 arrays with every element equal to 0, 1, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297906 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297906() {
    super(7, true, 0, 1, 3, 4);
  }
}
