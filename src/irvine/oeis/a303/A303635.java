package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303635 Number of nX7 0..1 arrays with every element unequal to 2 or 3 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303635 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303635() {
    super(7, Directions.VERTICAL, false, 2, 3);
  }
}
