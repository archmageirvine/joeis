package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298136 Number of n X 5 0..1 arrays with every element equal to 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298136 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298136() {
    super(5, true, 2, 3, 5, 7);
  }
}
