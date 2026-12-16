package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271335 Number of nXnXn triangular 0..3 arrays with new values introduced in sequential zero-upwards order and exactly one upright 2x2x2 triangle having values all equal.
 * @author Gregory Morse
 */
public class A271335 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271335() {
    super(4, Orientation.UPRIGHT, true, false);
  }
}
