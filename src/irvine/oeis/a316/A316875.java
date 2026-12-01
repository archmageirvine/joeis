package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316875 Number of n X 7 0..1 arrays with every element unequal to 0, 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316875 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316875() {
    super(7, false, 0, 1, 2, 3, 5, 6, 7);
  }
}
