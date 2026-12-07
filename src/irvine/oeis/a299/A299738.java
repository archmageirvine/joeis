package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299738 Number of n X 6 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299738 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299738() {
    super(6, true, 0, 1, 2, 3, 4, 5, 8);
  }
}
