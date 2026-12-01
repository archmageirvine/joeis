package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299565 Number of nX6 0..1 arrays with every element equal to 1, 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299565 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299565() {
    super(6, true, 1, 2, 3, 5, 7, 8);
  }
}
