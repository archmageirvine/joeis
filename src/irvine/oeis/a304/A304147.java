package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304147 Number of nX6 0..1 arrays with every element unequal to 1, 2, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304147 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304147() {
    super(6, false, 1, 2, 3, 6);
  }
}
