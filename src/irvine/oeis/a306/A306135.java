package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray;

/**
 * A306135 Number of nX7 0..1 arrays with every element unequal to 0, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306135 extends KingNeighborArray {

  /** Construct the sequence. */
  public A306135() {
    super(7, false, 0, 2, 3, 4, 6, 7);
  }
}
