package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304308 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304308 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304308() {
    super(6, false, 0, 1, 2, 3, 5);
  }
}
