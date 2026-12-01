package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303689 Number of nX7 0..1 arrays with every element unequal to 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303689 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303689() {
    super(7, false, 2, 3, 4);
  }
}
