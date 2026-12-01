package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298998 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298998 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298998() {
    super(5, true, 0, 1, 2, 3, 4, 6);
  }
}
