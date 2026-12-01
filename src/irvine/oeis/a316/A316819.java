package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316819 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316819 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316819() {
    super(5, false, 0, 1, 2, 3, 4, 6, 7);
  }
}
