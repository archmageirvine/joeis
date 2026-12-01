package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304774 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304774 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304774() {
    super(7, false, 0, 1, 2, 3, 7);
  }
}
