package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271336 Number of nXnXn triangular 0..4 arrays with new values introduced in sequential zero-upwards order and exactly one upright 2x2x2 triangle having values all equal.
 * @author Gregory Morse
 */
public class A271336 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271336() {
    super(5, Orientation.UPRIGHT, true, false);
  }
}
