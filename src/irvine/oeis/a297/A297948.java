package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297948 Number of nX5 0..1 arrays with every element equal to 1, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297948 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297948() {
    super(5, true, 1, 2, 3, 5);
  }
}
