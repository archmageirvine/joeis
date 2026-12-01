package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298284 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298284 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298284() {
    super(5, true, 0, 1, 2, 3, 6);
  }
}
