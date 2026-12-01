package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298767 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298767 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298767() {
    super(5, true, 1, 2, 3, 5, 8);
  }
}
