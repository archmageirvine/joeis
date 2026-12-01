package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303634 Number of nX6 0..1 arrays with every element unequal to 2 or 3 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303634 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303634() {
    super(6, Directions.VERTICAL, false, 2, 3);
  }
}
