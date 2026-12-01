package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300092 Number of nX4 0..1 arrays with every element equal to 0, 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300092 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300092() {
    super(4, true, 0, 2, 3, 5, 6, 7, 8);
  }
}
