package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray;

/**
 * A306050 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306050 extends KingNeighborArray {

  /** Construct the sequence. */
  public A306050() {
    super(5, false, 0, 1, 2, 3, 6, 7);
  }
}
