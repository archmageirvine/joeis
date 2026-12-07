package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298651 Number of nX6 0..1 arrays with every element equal to 1, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298651 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298651() {
    super(6, true, 1, 2, 3, 6, 7);
  }
}
