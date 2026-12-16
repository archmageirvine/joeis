package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271193 Number of nXnXn triangular 0..7 arrays with new values introduced in sequential zero-upwards order and exactly one upright 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271193 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271193() {
    super(8, Orientation.UPRIGHT, false, true);
  }
}
