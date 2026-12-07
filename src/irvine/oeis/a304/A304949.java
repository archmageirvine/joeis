package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304949 Number of n X 5 0..1 arrays with every element unequal to 0, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304949 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304949() {
    super(5, false, 0, 2, 3, 5, 7);
  }
}
