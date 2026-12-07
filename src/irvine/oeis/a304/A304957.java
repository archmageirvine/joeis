package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304957 Number of nX6 0..1 arrays with every element unequal to 1, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304957 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304957() {
    super(6, false, 1, 2, 3, 5, 7);
  }
}
