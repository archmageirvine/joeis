package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299013 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299013 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299013() {
    super(6, true, 0, 1, 2, 4, 5, 6);
  }
}
