package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298228 Number of nX6 0..1 arrays with every element equal to 0, 1, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298228 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298228() {
    super(6, true, 0, 1, 3, 4, 5);
  }
}
