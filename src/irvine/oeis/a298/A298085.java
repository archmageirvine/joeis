package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298085 Number of n X 6 0..1 arrays with every element equal to 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298085 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298085() {
    super(6, true, 2, 3, 5, 6);
  }
}
