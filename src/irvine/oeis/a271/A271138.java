package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271138 Number of nXnXn triangular 0..3 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271138 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271138() {
    super(4, Orientation.BOTH, false, true);
  }
}
