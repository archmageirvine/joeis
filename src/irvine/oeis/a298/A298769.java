package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298769 Number of nX7 0..1 arrays with every element equal to 1, 2, 3, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298769 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298769() {
    super(7, true, 1, 2, 3, 5, 8);
  }
}
