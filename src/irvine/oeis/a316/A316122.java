package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316122 Number of n X 7 0..1 arrays with every element unequal to 0, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316122 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316122() {
    super(7, false, 0, 2, 3, 5, 6, 7);
  }
}
