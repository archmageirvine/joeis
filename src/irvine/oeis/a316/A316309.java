package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316309 Number of nX6 0..1 arrays with every element unequal to 0, 1, 3, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316309 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316309() {
    super(6, false, 0, 1, 3, 4, 6, 8);
  }
}
