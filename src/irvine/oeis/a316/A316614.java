package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316614 Number of n X 7 0..1 arrays with every element unequal to 0, 1, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316614 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316614() {
    super(7, false, 0, 1, 3, 5, 7, 8);
  }
}
