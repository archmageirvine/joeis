package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304694 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304694 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304694() {
    super(5, false, 1, 2, 3, 5, 6);
  }
}
