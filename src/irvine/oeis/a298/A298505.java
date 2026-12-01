package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298505 Number of nX5 0..1 arrays with every element equal to 0, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298505 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298505() {
    super(5, true, 0, 2, 3, 4, 7);
  }
}
