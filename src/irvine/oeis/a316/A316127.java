package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316127 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316127 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316127() {
    super(5, false, 1, 2, 3, 5, 6, 7);
  }
}
