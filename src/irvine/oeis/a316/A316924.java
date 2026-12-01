package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316924 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316924 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316924() {
    super(7, false, 0, 1, 3, 4, 5, 6, 7);
  }
}
