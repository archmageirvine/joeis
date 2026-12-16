package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271243 Number of nXnXn triangular 0..5 arrays with new values introduced in sequential zero-upwards order and exactly one inverted 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271243 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271243() {
    super(6, Orientation.INVERTED, false, true);
  }
}
