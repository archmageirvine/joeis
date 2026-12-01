package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299311 Number of nX5 0..1 arrays with every element equal to 1, 2, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299311 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299311() {
    super(5, true, 1, 2, 4, 5, 6, 7);
  }
}
