package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298717 Number of nX6 0..1 arrays with every element equal to 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298717 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298717() {
    super(6, true, 2, 3, 4, 6, 7);
  }
}
