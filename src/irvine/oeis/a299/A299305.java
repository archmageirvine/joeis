package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299305 Number of nX6 0..1 arrays with every element equal to 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299305 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299305() {
    super(6, true, 1, 2, 3, 5, 6, 7);
  }
}
