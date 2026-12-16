package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271072 Number of nXnXn triangular 0..4 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all equal.
 * @author Gregory Morse
 */
public class A271072 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271072() {
    super(5, Orientation.BOTH, true, false);
  }
}
