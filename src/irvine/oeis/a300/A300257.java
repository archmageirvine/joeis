package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300257 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300257 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300257() {
    super(6, true, 0, 1, 2, 3, 4, 6, 7, 8);
  }
}
