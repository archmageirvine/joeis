package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271071 Number of nXnXn triangular 0..3 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all equal.
 * @author Gregory Morse
 */
public class A271071 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271071() {
    super(4, Orientation.BOTH, true, false);
  }
}
