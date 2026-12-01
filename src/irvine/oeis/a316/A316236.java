package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316236 Number of nX5 0..1 arrays with every element unequal to 0, 1, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316236 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316236() {
    super(5, false, 0, 1, 3, 4, 5, 8);
  }
}
