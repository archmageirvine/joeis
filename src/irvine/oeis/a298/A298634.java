package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298634 Number of nX7 0..1 arrays with every element equal to 0, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298634 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298634() {
    super(7, true, 0, 2, 3, 6, 7);
  }
}
