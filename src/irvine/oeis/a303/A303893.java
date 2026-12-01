package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303893 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303893 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303893() {
    super(5, false, 1, 2, 3, 4);
  }
}
