package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271139 Number of nXnXn triangular 0..4 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271139 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271139() {
    super(5, Orientation.BOTH, false, true);
  }
}
