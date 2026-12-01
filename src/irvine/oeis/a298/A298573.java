package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298573 Number of nX6 0..1 arrays with every element equal to 0, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298573 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298573() {
    super(6, true, 0, 2, 4, 5, 7);
  }
}
