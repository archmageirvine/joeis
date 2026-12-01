package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray;

/**
 * A306140 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306140 extends KingNeighborArray {

  /** Construct the sequence. */
  public A306140() {
    super(5, false, 1, 2, 3, 4, 6, 7);
  }
}
