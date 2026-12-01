package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316739 Number of nX7 0..1 arrays with every element unequal to 1, 2, 3, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316739 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316739() {
    super(7, false, 1, 2, 3, 6, 7, 8);
  }
}
