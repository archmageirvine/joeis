package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298316 Number of nX4 0..1 arrays with every element equal to 0, 1, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298316 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298316() {
    super(4, true, 0, 1, 3, 4, 6);
  }
}
