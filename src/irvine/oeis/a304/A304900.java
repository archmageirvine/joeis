package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304900 Number of nX7 0..1 arrays with every element unequal to 1, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304900 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304900() {
    super(7, false, 1, 2, 3, 4, 7);
  }
}
