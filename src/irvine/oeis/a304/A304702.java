package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304702 Number of nX6 0..1 arrays with every element unequal to 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304702 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304702() {
    super(6, false, 1, 2, 4, 5, 6);
  }
}
