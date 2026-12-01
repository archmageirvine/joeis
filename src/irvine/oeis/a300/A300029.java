package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300029 Number of nX7 0..1 arrays with every element equal to 0, 1, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300029 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300029() {
    super(7, true, 0, 1, 3, 4, 6, 7, 8);
  }
}
