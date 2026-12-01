package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray;

/**
 * A298132 Number of nX7 0..1 arrays with every element equal to 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298132 extends KingNeighborArray {

  /** Construct the sequence. */
  public A298132() {
    super(7, true, 2, 3, 4, 7);
  }
}
