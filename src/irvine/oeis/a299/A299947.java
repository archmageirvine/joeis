package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299947 Number of n X 7 0..1 arrays with every element equal to 0, 1, 2, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299947 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299947() {
    super(7, true, 0, 1, 2, 4, 6, 7, 8);
  }
}
