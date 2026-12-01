package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298151 Number of nX5 0..1 arrays with every element equal to 0, 1, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298151 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298151() {
    super(5, true, 0, 1, 3, 4, 5, 8);
  }
}
