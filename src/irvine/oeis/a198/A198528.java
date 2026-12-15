package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198528
 * @author Gregory Morse
 */
public class A198528 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198528() {
    super(5, Degree.AT_MOST_TWO, false, 1);
  }
}
