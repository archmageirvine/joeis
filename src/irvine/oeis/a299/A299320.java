package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299320 Number of nX7 0..1 arrays with every element equal to 0, 3, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299320 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299320() {
    super(7, true, 0, 3, 4, 5, 6, 7);
  }
}
