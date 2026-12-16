package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271405 Number of nXnXn triangular 0..6 arrays with new values introduced in sequential zero-upwards order and exactly one inverted 2x2x2 triangle having values all equal.
 * @author Gregory Morse
 */
public class A271405 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271405() {
    super(7, Orientation.INVERTED, true, false);
  }
}
