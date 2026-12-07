package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298130 Number of nX5 0..1 arrays with every element equal to 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298130 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298130() {
    super(5, true, 2, 3, 4, 7);
  }
}
