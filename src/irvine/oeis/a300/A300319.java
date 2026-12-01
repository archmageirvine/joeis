package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300319 Number of n X 6 0..1 arrays with every element equal to 0, 1, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300319 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300319() {
    super(6, true, 0, 1, 3, 4, 5, 6, 7, 8);
  }
}
