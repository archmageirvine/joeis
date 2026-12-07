package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298385 Number of nX4 0..1 arrays with every element equal to 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298385 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298385() {
    super(4, true, 1, 2, 3, 5, 6);
  }
}
