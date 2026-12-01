package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304951 Number of n X 7 0..1 arrays with every element unequal to 0, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304951 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304951() {
    super(7, false, 0, 2, 3, 5, 7);
  }
}
