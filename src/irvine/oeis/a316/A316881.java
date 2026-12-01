package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316881 Number of n X 6 0..1 arrays with every element unequal to 0, 1, 2, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316881 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316881() {
    super(6, false, 0, 1, 2, 4, 5, 6, 7);
  }
}
