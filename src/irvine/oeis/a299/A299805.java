package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299805 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299805 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299805() {
    super(7, true, 0, 1, 2, 4, 5, 6, 8);
  }
}
