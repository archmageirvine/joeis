package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298145 Number of nX7 0..1 arrays with every element equal to 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298145 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298145() {
    super(7, true, 2, 3, 6, 7);
  }
}
