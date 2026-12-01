package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304674 Number of nX6 0..1 arrays with every element unequal to 0, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304674 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304674() {
    super(6, false, 0, 2, 3, 5, 6);
  }
}
