package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316880 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 4, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316880 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316880() {
    super(5, false, 0, 1, 2, 4, 5, 6, 7);
  }
}
