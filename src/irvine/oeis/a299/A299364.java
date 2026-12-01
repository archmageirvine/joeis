package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299364 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299364 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299364() {
    super(6, true, 0, 2, 3, 4, 5, 8);
  }
}
