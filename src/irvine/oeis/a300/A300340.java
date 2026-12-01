package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300340 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300340 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300340() {
    super(6, true, 0, 2, 3, 4, 5, 6, 7, 8);
  }
}
