package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300112 Number of nX5 0..1 arrays with every element equal to 1, 2, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300112 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300112() {
    super(5, true, 1, 2, 4, 5, 6, 7, 8);
  }
}
