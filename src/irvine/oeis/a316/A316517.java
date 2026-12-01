package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316517 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316517 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316517() {
    super(7, false, 0, 1, 2, 3, 7, 8);
  }
}
