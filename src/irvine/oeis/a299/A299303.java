package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299303 Number of nX4 0..1 arrays with every element equal to 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299303 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299303() {
    super(4, true, 1, 2, 3, 5, 6, 7);
  }
}
