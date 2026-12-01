package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304549 Number of nX6 0..1 arrays with every element unequal to 0, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304549 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304549() {
    super(6, false, 0, 2, 3, 4, 6);
  }
}
