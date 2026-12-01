package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298574 Number of nX7 0..1 arrays with every element equal to 0, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298574 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298574() {
    super(7, true, 0, 2, 4, 5, 7);
  }
}
