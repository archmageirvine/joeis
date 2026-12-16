package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271074 Number of nXnXn triangular 0..6 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all equal.
 * @author Gregory Morse
 */
public class A271074 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271074() {
    super(7, Orientation.BOTH, true, false);
  }
}
