package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299520 Number of n X 7 0..1 arrays with every element equal to 0, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299520 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299520() {
    super(7, true, 0, 3, 4, 5, 6, 8);
  }
}
