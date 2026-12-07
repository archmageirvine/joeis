package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298901 Number of nX7 0..1 arrays with every element equal to 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298901 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298901() {
    super(7, true, 3, 4, 5, 6, 8);
  }
}
