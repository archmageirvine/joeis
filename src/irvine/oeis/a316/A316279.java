package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316279 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316279 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316279() {
    super(5, false, 1, 2, 3, 4, 5, 8);
  }
}
