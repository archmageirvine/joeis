package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298324 Number of nX4 0..1 arrays with every element equal to 0, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298324 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298324() {
    super(4, true, 0, 2, 3, 4, 6);
  }
}
