package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298831 Number of nX5 0..1 arrays with every element equal to 1, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298831 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298831() {
    super(5, true, 1, 3, 4, 5, 8);
  }
}
