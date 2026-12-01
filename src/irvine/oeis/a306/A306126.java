package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray;

/**
 * A306126 Number of nX5 0..1 arrays with every element unequal to 0, 1, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306126 extends KingNeighborArray {

  /** Construct the sequence. */
  public A306126() {
    super(5, false, 0, 1, 3, 4, 6, 7);
  }
}
