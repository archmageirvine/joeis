package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299461 Number of nX4 0..1 arrays with every element equal to 1, 2, 3, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299461 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299461() {
    super(4, true, 1, 2, 3, 5, 6, 8);
  }
}
