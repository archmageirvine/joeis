package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298666 Number of nX7 0..1 arrays with every element equal to 0, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298666 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298666() {
    super(7, true, 0, 3, 4, 6, 7);
  }
}
