package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298194 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298194 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298194() {
    super(7, true, 0, 1, 2, 3, 5);
  }
}
