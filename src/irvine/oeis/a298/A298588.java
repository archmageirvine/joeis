package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298588 Number of nX7 0..1 arrays with every element equal to 0, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298588 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298588() {
    super(7, true, 0, 3, 4, 5, 7);
  }
}
