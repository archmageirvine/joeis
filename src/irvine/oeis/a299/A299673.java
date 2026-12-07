package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299673 Number of n X 6 0..1 arrays with every element equal to 0, 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299673 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299673() {
    super(6, true, 0, 1, 2, 3, 5, 6, 7);
  }
}
