package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303895 Number of nX7 0..1 arrays with every element unequal to 1, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303895 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303895() {
    super(7, false, 1, 2, 3, 4);
  }
}
