package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303807 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303807 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303807() {
    super(7, false, 0, 1, 3, 4);
  }
}
