package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199101
 * @author Gregory Morse
 */
public class A199101 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199101() {
    super(3, Degree.AT_MOST_TWO, false, 1, true);
  }
}
