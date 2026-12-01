package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300106 Number of nX6 0..1 arrays with every element equal to 1, 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300106 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300106() {
    super(6, true, 1, 2, 3, 5, 6, 7, 8);
  }
}
