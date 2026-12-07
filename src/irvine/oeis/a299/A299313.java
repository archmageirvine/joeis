package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299313 Number of nX7 0..1 arrays with every element equal to 1, 2, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299313 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299313() {
    super(7, true, 1, 2, 4, 5, 6, 7);
  }
}
