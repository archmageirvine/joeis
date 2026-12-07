package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316684 Number of n X 6 0..1 arrays with every element unequal to 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316684 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316684() {
    super(6, false, 2, 3, 4, 5, 7, 8);
  }
}
