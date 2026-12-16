package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271241 Number of n X n X n triangular 0..3 arrays with new values introduced in sequential zero-upwards order and exactly one inverted 2 X 2 X 2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271241 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271241() {
    super(4, Orientation.INVERTED, false, true);
  }
}
