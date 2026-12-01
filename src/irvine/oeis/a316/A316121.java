package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316121 Number of nX6 0..1 arrays with every element unequal to 0, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316121 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316121() {
    super(6, false, 0, 2, 3, 5, 6, 7);
  }
}
