package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299006 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299006 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299006() {
    super(6, true, 0, 1, 2, 3, 5, 6);
  }
}
