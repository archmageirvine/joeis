package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298843 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298843 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298843() {
    super(5, true, 1, 2, 3, 6, 8);
  }
}
