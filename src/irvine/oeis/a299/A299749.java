package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299749 Number of nX4 0..1 arrays with every element equal to 0, 1, 2, 3, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299749 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299749() {
    super(4, true, 0, 1, 2, 3, 5, 6, 8);
  }
}
