package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298491 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298491 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298491() {
    super(5, true, 0, 1, 2, 4, 7);
  }
}
