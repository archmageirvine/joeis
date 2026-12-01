package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304892 Number of nX6 0..1 arrays with every element unequal to 0, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304892 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304892() {
    super(6, false, 0, 2, 3, 4, 7);
  }
}
