package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317070 Number of nX6 0..1 arrays with every element unequal to 1, 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317070 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317070() {
    super(6, false, 1, 2, 3, 4, 5, 6, 8);
  }
}
