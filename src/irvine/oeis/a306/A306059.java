package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray;

/**
 * A306059 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306059 extends KingNeighborArray {

  /** Construct the sequence. */
  public A306059() {
    super(7, false, 0, 1, 2, 4, 6, 7);
  }
}
