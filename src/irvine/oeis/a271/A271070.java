package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271070 Number of nXnXn triangular 0..2 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all equal.
 * @author Gregory Morse
 */
public class A271070 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271070() {
    super(3, Orientation.BOTH, true, false);
  }
}
