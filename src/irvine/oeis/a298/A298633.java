package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298633 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298633 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298633() {
    super(6, true, 0, 2, 3, 6, 7);
  }
}
