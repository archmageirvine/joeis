package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304056 Number of nX6 0..1 arrays with every element unequal to 1, 2, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304056 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304056() {
    super(6, false, 1, 2, 4, 5);
  }
}
