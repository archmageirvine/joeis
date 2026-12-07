package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298319 Number of nX7 0..1 arrays with every element equal to 0, 1, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298319 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298319() {
    super(7, true, 0, 1, 3, 4, 6);
  }
}
