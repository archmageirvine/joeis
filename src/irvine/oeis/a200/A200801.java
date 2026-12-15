package irvine.oeis.a200;

import irvine.oeis.NeighborDegreeArray;

/**
 * A200801
 * @author Gregory Morse
 */
public class A200801 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A200801() {
    super(4, Degree.AT_MOST_TWO, false, 1);
  }
}
