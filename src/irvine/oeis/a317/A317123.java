package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317123 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317123 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317123() {
    super(6, false, 0, 1, 2, 3, 5, 7, 8);
  }
}
