package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304138 Number of nX5 0..1 arrays with every element unequal to 0, 2, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304138 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304138() {
    super(5, false, 0, 2, 3, 6);
  }
}
