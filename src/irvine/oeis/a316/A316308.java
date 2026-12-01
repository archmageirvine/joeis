package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316308 Number of nX5 0..1 arrays with every element unequal to 0, 1, 3, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316308 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316308() {
    super(5, false, 0, 1, 3, 4, 6, 8);
  }
}
