package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299818 Number of n X 5 0..1 arrays with every element equal to 0, 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299818 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299818() {
    super(5, true, 0, 2, 3, 4, 5, 6, 8);
  }
}
