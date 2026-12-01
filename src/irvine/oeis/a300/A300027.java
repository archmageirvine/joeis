package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300027 Number of nX5 0..1 arrays with every element equal to 0, 1, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300027 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300027() {
    super(5, true, 0, 1, 3, 4, 6, 7, 8);
  }
}
