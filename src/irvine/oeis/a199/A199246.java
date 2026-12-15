package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199246
 * @author Gregory Morse
 */
public class A199246 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199246() {
    super(3, Degree.ZERO_OR_TWO, false, 1, true);
  }
}
