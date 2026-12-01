package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298572 Number of nX5 0..1 arrays with every element equal to 0, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298572 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298572() {
    super(5, true, 0, 2, 4, 5, 7);
  }
}
