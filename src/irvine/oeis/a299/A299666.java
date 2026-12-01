package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299666 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299666 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299666() {
    super(6, true, 0, 1, 2, 3, 4, 6, 7);
  }
}
