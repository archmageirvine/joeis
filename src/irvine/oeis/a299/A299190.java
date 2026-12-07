package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299190 Number of nX4 0..1 arrays with every element equal to 0, 1, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299190 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299190() {
    super(4, true, 0, 1, 3, 4, 6, 7);
  }
}
