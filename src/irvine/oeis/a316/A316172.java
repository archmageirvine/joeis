package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316172 Number of nX4 0..1 arrays with every element unequal to 1, 2, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316172 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316172() {
    super(4, false, 1, 2, 4, 5, 6, 7);
  }
}
