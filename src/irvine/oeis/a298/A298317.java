package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298317 Number of n X 5 0..1 arrays with every element equal to 0, 1, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298317 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298317() {
    super(5, true, 0, 1, 3, 4, 6);
  }
}
