package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316573 Number of nX5 0..1 arrays with every element unequal to 0, 2, 3, 4, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316573 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316573() {
    super(5, false, 0, 2, 3, 4, 7, 8);
  }
}
