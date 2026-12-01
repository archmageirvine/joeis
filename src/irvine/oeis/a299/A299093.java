package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299093 Number of n X 4 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299093 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299093() {
    super(4, true, 0, 1, 2, 4, 5, 7);
  }
}
