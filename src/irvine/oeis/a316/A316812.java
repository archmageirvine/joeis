package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316812 Number of n X 5 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316812 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316812() {
    super(5, false, 0, 1, 2, 3, 4, 5, 7);
  }
}
