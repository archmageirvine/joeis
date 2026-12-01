package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316303 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316303 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316303() {
    super(7, false, 0, 1, 2, 4, 6, 8);
  }
}
