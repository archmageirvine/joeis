package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298326 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298326 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298326() {
    super(6, true, 0, 2, 3, 4, 6);
  }
}
