package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271434 Number of nXnXn triangular 0..3 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all equal and exactly one 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271434 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271434() {
    super(4, Orientation.BOTH, true, true);
  }
}
