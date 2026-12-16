package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271436 Number of nXnXn triangular 0..5 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all equal and exactly one 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271436 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271436() {
    super(6, Orientation.BOTH, true, true);
  }
}
