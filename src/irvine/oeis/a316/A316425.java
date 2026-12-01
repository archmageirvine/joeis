package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316425 Number of nX6 0..1 arrays with every element unequal to 0, 1, 3, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316425 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316425() {
    super(6, false, 0, 1, 3, 5, 6, 8);
  }
}
