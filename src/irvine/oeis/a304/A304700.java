package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304700 Number of nX4 0..1 arrays with every element unequal to 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304700 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304700() {
    super(4, false, 1, 2, 4, 5, 6);
  }
}
