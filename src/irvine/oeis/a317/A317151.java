package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317151 Number of n X 6 0..1 arrays with every element unequal to 0, 1, 2, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317151 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317151() {
    super(6, false, 0, 1, 2, 4, 5, 7, 8);
  }
}
