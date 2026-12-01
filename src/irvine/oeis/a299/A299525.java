package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299525 Number of nX5 0..1 arrays with every element equal to 1, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299525 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299525() {
    super(5, true, 1, 3, 4, 5, 6, 8);
  }
}
