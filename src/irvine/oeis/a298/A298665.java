package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298665 Number of nX6 0..1 arrays with every element equal to 0, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298665 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298665() {
    super(6, true, 0, 3, 4, 6, 7);
  }
}
