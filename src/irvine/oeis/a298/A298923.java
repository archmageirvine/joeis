package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298923 Number of n X 7 0..1 arrays with every element equal to 1, 3, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298923 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298923() {
    super(7, true, 1, 3, 5, 7, 8);
  }
}
