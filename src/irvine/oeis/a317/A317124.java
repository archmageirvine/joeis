package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317124 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317124 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317124() {
    super(7, false, 0, 1, 2, 3, 5, 7, 8);
  }
}
