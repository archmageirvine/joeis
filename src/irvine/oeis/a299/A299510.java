package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299510 Number of n X 4 0..1 arrays with every element equal to 1, 2, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299510 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299510() {
    super(4, true, 1, 2, 4, 5, 6, 8);
  }
}
