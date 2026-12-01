package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298099 Number of nX7 0..1 arrays with every element equal to 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298099 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298099() {
    super(7, true, 3, 4, 5, 6);
  }
}
