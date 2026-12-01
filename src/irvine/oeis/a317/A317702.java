package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317702 Number of n X 7 0..1 arrays with every element unequal to 0, 2, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317702 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317702() {
    super(7, false, 0, 2, 3, 4, 5, 6, 7, 8);
  }
}
