package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298892 Number of nX5 0..1 arrays with every element equal to 2, 3, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298892 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298892() {
    super(5, true, 2, 3, 5, 6, 8);
  }
}
