package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316208 Number of n X 7 0..1 arrays with every element unequal to 0, 1, 2, 3, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316208 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316208() {
    super(7, false, 0, 1, 2, 3, 5, 8);
  }
}
