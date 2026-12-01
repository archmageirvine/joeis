package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316382 Number of nX7 0..1 arrays with every element unequal to 1, 2, 3, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316382 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316382() {
    super(7, false, 1, 2, 3, 4, 6, 8);
  }
}
