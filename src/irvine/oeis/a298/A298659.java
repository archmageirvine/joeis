package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298659 Number of nX7 0..1 arrays with every element equal to 1, 2, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298659 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298659() {
    super(7, true, 1, 2, 4, 6, 7);
  }
}
