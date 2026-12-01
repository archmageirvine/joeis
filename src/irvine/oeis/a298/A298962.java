package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298962 Number of nX7 0..1 arrays with every element equal to 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298962 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298962() {
    super(7, true, 3, 5, 6, 7, 8);
  }
}
