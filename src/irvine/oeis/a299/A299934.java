package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299934 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299934 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299934() {
    super(5, true, 1, 2, 3, 4, 5, 7, 8);
  }
}
