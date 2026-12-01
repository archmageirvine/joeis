package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316302 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316302 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316302() {
    super(6, false, 0, 1, 2, 4, 6, 8);
  }
}
