package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299599 Number of n X 5 0..1 arrays with every element equal to 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299599 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299599() {
    super(5, true, 2, 3, 4, 5, 7, 8);
  }
}
