package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316931 Number of n X 7 0..1 arrays with every element unequal to 0, 2, 3, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316931 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316931() {
    super(7, false, 0, 2, 3, 4, 5, 6, 7);
  }
}
