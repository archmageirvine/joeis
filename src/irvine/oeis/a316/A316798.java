package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316798 Number of nX5 0..1 arrays with every element unequal to 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316798 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316798() {
    super(5, false, 2, 3, 5, 6, 7, 8);
  }
}
