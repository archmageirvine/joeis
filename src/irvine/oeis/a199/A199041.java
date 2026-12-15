package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199041
 * @author Gregory Morse
 */
public class A199041 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199041() {
    super(3, Degree.ONE_OR_TWO, false, 1, true);
  }
}
