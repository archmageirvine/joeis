package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298392 Number of nX4 0..1 arrays with every element equal to 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298392 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298392() {
    super(4, true, 1, 2, 4, 5, 6);
  }
}
