package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298628 Number of n X 7 0..1 arrays with every element equal to 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298628 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298628() {
    super(7, true, 2, 3, 4, 5, 7);
  }
}
