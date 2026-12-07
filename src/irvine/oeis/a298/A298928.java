package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298928 Number of nX6 0..1 arrays with every element equal to 2, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298928 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298928() {
    super(6, true, 2, 3, 5, 7, 8);
  }
}
