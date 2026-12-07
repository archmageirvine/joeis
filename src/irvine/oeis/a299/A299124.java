package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299124 Number of nX4 0..1 arrays with every element equal to 0, 1, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299124 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299124() {
    super(4, true, 0, 1, 3, 4, 5, 7);
  }
}
