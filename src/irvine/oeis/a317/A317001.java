package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317001 Number of n X 5 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317001 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317001() {
    super(5, false, 0, 1, 2, 3, 4, 6, 8);
  }
}
