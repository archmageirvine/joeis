package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303688 Number of nX6 0..1 arrays with every element unequal to 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303688 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303688() {
    super(6, false, 2, 3, 4);
  }
}
