package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298885 Number of nX5 0..1 arrays with every element equal to 1, 2, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298885 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298885() {
    super(5, true, 1, 2, 4, 6, 8);
  }
}
