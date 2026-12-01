package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300032 Number of nX5 0..1 arrays with every element equal to 0, 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300032 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300032() {
    super(5, true, 0, 2, 3, 4, 6, 7, 8);
  }
}
