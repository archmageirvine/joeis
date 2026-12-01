package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303885 Number of nX5 0..1 arrays with every element unequal to 0, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303885 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303885() {
    super(5, false, 0, 2, 3, 4);
  }
}
