package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299936 Number of nX7 0..1 arrays with every element equal to 1, 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299936 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299936() {
    super(7, true, 1, 2, 3, 4, 5, 7, 8);
  }
}
