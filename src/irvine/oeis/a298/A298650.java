package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298650 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298650 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298650() {
    super(5, true, 1, 2, 3, 6, 7);
  }
}
