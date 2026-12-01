package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299876 Number of n X 5 0..1 arrays with every element equal to 0, 1, 2, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299876 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299876() {
    super(5, true, 0, 1, 2, 4, 5, 7, 8);
  }
}
