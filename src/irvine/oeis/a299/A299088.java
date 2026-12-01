package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299088 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299088 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299088() {
    super(7, true, 0, 1, 2, 3, 5, 7);
  }
}
