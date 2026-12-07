package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304262 Number of nX7 0..1 arrays with every element unequal to 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304262 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304262() {
    super(7, false, 2, 3, 5, 7);
  }
}
