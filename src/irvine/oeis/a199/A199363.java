package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199363
 * @author Gregory Morse
 */
public class A199363 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199363() {
    super(4, Degree.ONE_OR_TWO, false, 1, true);
  }
}
