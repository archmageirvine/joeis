package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198669
 * @author Gregory Morse
 */
public class A198669 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198669() {
    super(5, Degree.ONE_OR_TWO, false, 1);
  }
}
