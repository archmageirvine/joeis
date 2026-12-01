package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317034 Number of n X 6 0..1 arrays with every element unequal to 0, 1, 2, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317034 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317034() {
    super(6, false, 0, 1, 2, 4, 5, 6, 8);
  }
}
