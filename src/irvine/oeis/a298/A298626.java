package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298626 Number of nX5 0..1 arrays with every element equal to 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298626 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298626() {
    super(5, true, 2, 3, 4, 5, 7);
  }
}
