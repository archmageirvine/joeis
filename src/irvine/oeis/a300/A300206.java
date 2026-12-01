package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300206 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300206 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300206() {
    super(6, true, 0, 1, 2, 3, 4, 5, 6, 8);
  }
}
