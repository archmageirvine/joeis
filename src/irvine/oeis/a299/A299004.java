package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299004 Number of nX4 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299004 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299004() {
    super(4, true, 0, 1, 2, 3, 5, 6);
  }
}
