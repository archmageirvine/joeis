package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300258 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300258 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300258() {
    super(7, true, 0, 1, 2, 3, 4, 6, 7, 8);
  }
}
