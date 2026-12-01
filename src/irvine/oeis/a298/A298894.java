package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298894 Number of nX7 0..1 arrays with every element equal to 2, 3, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298894 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298894() {
    super(7, true, 2, 3, 5, 6, 8);
  }
}
