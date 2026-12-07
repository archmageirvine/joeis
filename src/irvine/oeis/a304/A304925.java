package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304925 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304925 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304925() {
    super(7, false, 0, 1, 2, 5, 7);
  }
}
