package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300212 Number of n X 5 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300212 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300212() {
    super(5, true, 0, 1, 2, 3, 4, 5, 7, 8);
  }
}
