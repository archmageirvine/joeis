package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271192 Number of nXnXn triangular 0..6 arrays with new values introduced in sequential zero-upwards order and exactly one upright 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271192 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271192() {
    super(7, Orientation.UPRIGHT, false, true);
  }
}
