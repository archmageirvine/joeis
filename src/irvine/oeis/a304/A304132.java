package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304132 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304132 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304132() {
    super(7, false, 0, 1, 3, 6);
  }
}
