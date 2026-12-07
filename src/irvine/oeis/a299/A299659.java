package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299659 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299659 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299659() {
    super(6, true, 0, 1, 2, 3, 4, 5, 7);
  }
}
