package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299727 Number of nX7 0..1 arrays with every element equal to 1, 2, 3, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299727 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299727() {
    super(7, true, 1, 2, 3, 4, 5, 6, 7);
  }
}
