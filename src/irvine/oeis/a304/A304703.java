package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304703 Number of nX7 0..1 arrays with every element unequal to 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304703 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304703() {
    super(7, false, 1, 2, 4, 5, 6);
  }
}
