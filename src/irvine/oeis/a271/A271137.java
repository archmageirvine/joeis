package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271137 Number of n X n X n triangular 0..2 arrays with new values introduced in sequential zero-upwards order and exactly one 2 X 2 X 2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271137 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271137() {
    super(3, Orientation.BOTH, false, true);
  }
}
