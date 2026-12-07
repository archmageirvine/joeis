package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298060 Number of n X 5 0..1 arrays with every element equal to 1, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298060 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298060() {
    super(5, true, 1, 3, 4, 6);
  }
}
