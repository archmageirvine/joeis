package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317524 Number of n X 7 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317524 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317524() {
    super(7, false, 0, 1, 2, 3, 4, 5, 6, 8);
  }
}
