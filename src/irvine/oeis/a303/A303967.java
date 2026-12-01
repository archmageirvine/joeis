package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303967 Number of nX6 0..1 arrays with every element unequal to 0, 1, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303967 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303967() {
    super(6, false, 0, 1, 3, 5);
  }
}
