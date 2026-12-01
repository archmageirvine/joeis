package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298277 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298277 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298277() {
    super(5, true, 1, 2, 3, 4, 5);
  }
}
