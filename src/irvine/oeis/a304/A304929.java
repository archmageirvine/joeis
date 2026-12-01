package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304929 Number of nX6 0..1 arrays with every element unequal to 0, 1, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304929 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304929() {
    super(6, false, 0, 1, 3, 5, 7);
  }
}
