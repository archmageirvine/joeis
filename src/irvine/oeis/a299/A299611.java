package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299611 Number of nX7 0..1 arrays with every element equal to 1, 2, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299611 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299611() {
    super(7, true, 1, 2, 4, 6, 7, 8);
  }
}
