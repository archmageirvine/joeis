package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303806 Number of nX6 0..1 arrays with every element unequal to 0, 1, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303806 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303806() {
    super(6, false, 0, 1, 3, 4);
  }
}
