package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299348 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299348 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299348() {
    super(6, true, 0, 1, 2, 4, 5, 8);
  }
}
