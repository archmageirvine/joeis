package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299803 Number of n X 5 0..1 arrays with every element equal to 0, 1, 2, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299803 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299803() {
    super(5, true, 0, 1, 2, 4, 5, 6, 8);
  }
}
