package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298386 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298386 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298386() {
    super(5, true, 1, 2, 3, 5, 6);
  }
}
