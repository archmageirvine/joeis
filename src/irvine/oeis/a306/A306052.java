package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray;

/**
 * A306052 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306052 extends KingNeighborArray {

  /** Construct the sequence. */
  public A306052() {
    super(7, false, 0, 1, 2, 3, 6, 7);
  }
}
