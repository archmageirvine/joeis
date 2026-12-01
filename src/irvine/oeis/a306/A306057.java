package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray;

/**
 * A306057 Number of n X 5 0..1 arrays with every element unequal to 0, 1, 2, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306057 extends KingNeighborArray {

  /** Construct the sequence. */
  public A306057() {
    super(5, false, 0, 1, 2, 4, 6, 7);
  }
}
