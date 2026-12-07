package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303894 Number of n X 6 0..1 arrays with every element unequal to 1, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303894 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303894() {
    super(6, false, 1, 2, 3, 4);
  }
}
