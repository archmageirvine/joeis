package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304008 Number of nX6 0..1 arrays with every element unequal to 0, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304008 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304008() {
    super(6, false, 0, 2, 3, 5);
  }
}
