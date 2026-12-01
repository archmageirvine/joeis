package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298708 Number of nX4 0..1 arrays with every element equal to 1, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298708 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298708() {
    super(4, true, 1, 3, 4, 6, 7);
  }
}
