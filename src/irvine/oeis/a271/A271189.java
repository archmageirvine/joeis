package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271189 Number of n X n X n triangular 0..3 arrays with new values introduced in sequential zero-upwards order and exactly one upright 2 X 2 X 2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271189 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271189() {
    super(4, Orientation.UPRIGHT, false, true);
  }
}
