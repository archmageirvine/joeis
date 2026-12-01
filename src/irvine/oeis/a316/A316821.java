package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316821 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316821 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316821() {
    super(7, false, 0, 1, 2, 3, 4, 6, 7);
  }
}
