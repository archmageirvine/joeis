package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303687 Number of nX5 0..1 arrays with every element unequal to 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303687 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303687() {
    super(5, false, 2, 3, 4);
  }
}
