package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299885 Number of nX7 0..1 arrays with every element equal to 0, 1, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299885 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299885() {
    super(7, true, 0, 1, 3, 4, 5, 7, 8);
  }
}
