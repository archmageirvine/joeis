package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299737 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299737 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299737() {
    super(5, true, 0, 1, 2, 3, 4, 5, 8);
  }
}
