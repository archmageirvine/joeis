package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271433 Number of nXnXn triangular 0..2 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all equal and exactly one 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271433 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271433() {
    super(3, Orientation.BOTH, true, true);
  }
}
