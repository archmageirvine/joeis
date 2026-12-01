package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298781 Number of nX7 0..1 arrays with every element equal to 0, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298781 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298781() {
    super(7, true, 0, 3, 4, 5, 8);
  }
}
