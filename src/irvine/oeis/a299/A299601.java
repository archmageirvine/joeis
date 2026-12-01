package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299601 Number of n X 7 0..1 arrays with every element equal to 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299601 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299601() {
    super(7, true, 2, 3, 4, 5, 7, 8);
  }
}
