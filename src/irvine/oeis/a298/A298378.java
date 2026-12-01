package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298378 Number of nX4 0..1 arrays with every element equal to 0, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298378 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298378() {
    super(4, true, 0, 2, 3, 5, 6);
  }
}
