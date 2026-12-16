package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271337 Number of nXnXn triangular 0..5 arrays with new values introduced in sequential zero-upwards order and exactly one upright 2x2x2 triangle having values all equal.
 * @author Gregory Morse
 */
public class A271337 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271337() {
    super(6, Orientation.UPRIGHT, true, false);
  }
}
