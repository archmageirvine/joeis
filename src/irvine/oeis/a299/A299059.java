package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299059 Number of n X 7 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299059 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299059() {
    super(7, true, 0, 2, 3, 4, 5, 6);
  }
}
