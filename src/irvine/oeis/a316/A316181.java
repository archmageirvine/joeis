package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316181 Number of n X 6 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316181 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316181() {
    super(6, false, 0, 1, 2, 3, 4, 8);
  }
}
