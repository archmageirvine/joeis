package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298442 Number of n X 6 0..1 arrays with every element equal to 0, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298442 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298442() {
    super(6, true, 0, 3, 4, 5, 6);
  }
}
