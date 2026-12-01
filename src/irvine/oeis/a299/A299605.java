package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299605 Number of nX6 0..1 arrays with every element equal to 1, 2, 3, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299605 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299605() {
    super(6, true, 1, 2, 3, 6, 7, 8);
  }
}
