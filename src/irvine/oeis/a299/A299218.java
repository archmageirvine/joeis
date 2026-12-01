package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299218 Number of n X 5 0..1 arrays with every element equal to 0, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299218 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299218() {
    super(5, true, 0, 2, 3, 4, 6, 7);
  }
}
