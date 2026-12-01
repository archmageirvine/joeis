package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298839 Number of nX6 0..1 arrays with every element equal to 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298839 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298839() {
    super(6, true, 2, 3, 4, 5, 8);
  }
}
