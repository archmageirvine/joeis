package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316216 Number of n X 6 0..1 arrays with every element unequal to 0, 1, 2, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316216 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316216() {
    super(6, false, 0, 1, 2, 4, 5, 8);
  }
}
