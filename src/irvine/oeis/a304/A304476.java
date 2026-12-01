package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304476 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304476 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304476() {
    super(5, false, 0, 1, 2, 4, 6);
  }
}
