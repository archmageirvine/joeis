package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271191 Number of nXnXn triangular 0..5 arrays with new values introduced in sequential zero-upwards order and exactly one upright 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271191 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271191() {
    super(6, Orientation.UPRIGHT, false, true);
  }
}
