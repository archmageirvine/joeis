package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316288 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316288 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316288() {
    super(7, false, 0, 1, 2, 3, 6, 8);
  }
}
