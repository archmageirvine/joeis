package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304673 Number of n X 5 0..1 arrays with every element unequal to 0, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304673 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304673() {
    super(5, false, 0, 2, 3, 5, 6);
  }
}
