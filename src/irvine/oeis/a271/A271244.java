package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271244 Number of nXnXn triangular 0..6 arrays with new values introduced in sequential zero-upwards order and exactly one inverted 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271244 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271244() {
    super(7, Orientation.INVERTED, false, true);
  }
}
