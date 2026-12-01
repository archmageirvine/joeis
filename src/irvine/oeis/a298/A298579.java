package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298579 Number of nX5 0..1 arrays with every element equal to 1, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298579 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298579() {
    super(5, true, 1, 2, 4, 5, 7);
  }
}
