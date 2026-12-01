package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300107 Number of nX7 0..1 arrays with every element equal to 1, 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300107 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300107() {
    super(7, true, 1, 2, 3, 5, 6, 7, 8);
  }
}
