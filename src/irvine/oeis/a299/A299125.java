package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299125 Number of n X 5 0..1 arrays with every element equal to 0, 1, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299125 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299125() {
    super(5, true, 0, 1, 3, 4, 5, 7);
  }
}
