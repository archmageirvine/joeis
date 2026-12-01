package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304958 Number of nX7 0..1 arrays with every element unequal to 1, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304958 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304958() {
    super(7, false, 1, 2, 3, 5, 7);
  }
}
