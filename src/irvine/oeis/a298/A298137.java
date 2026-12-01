package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298137 Number of nX6 0..1 arrays with every element equal to 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298137 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298137() {
    super(6, true, 2, 3, 5, 7);
  }
}
