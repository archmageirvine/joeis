package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray;

/**
 * A316762 Number of nX7 0..1 arrays with every element unequal to 2, 3, 4, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316762 extends KingNeighborArray {

  /** Construct the sequence. */
  public A316762() {
    super(7, false, 2, 3, 4, 6, 7, 8);
  }
}
