package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298557 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298557 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298557() {
    super(5, true, 1, 2, 3, 5, 7);
  }
}
