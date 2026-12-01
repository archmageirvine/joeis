package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316237 Number of nX6 0..1 arrays with every element unequal to 0, 1, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316237 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316237() {
    super(6, false, 0, 1, 3, 4, 5, 8);
  }
}
