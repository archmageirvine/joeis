package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299802 Number of n X 4 0..1 arrays with every element equal to 0, 1, 2, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299802 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299802() {
    super(4, true, 0, 1, 2, 4, 5, 6, 8);
  }
}
