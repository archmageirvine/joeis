package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199230
 * @author Gregory Morse
 */
public class A199230 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199230() {
    super(3, Degree.AT_MOST_ONE, false, 1, true);
  }
}
