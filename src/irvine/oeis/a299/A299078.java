package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299078 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299078 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299078() {
    super(5, true, 0, 1, 2, 3, 4, 7);
  }
}
