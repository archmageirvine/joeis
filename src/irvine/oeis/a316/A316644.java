package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316644 Number of nX4 0..1 arrays with every element unequal to 1, 2, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316644 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316644() {
    super(4, false, 1, 2, 4, 5, 7, 8);
  }
}
