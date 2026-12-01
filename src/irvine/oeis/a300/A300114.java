package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300114 Number of nX7 0..1 arrays with every element equal to 1, 2, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300114 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300114() {
    super(7, true, 1, 2, 4, 5, 6, 7, 8);
  }
}
