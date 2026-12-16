package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271516 Number of nXnXn triangular 0..4 arrays with new values introduced in sequential zero-upwards order and exactly one upright 2x2x2 triangle having values all equal and exactly one upright 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271516 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271516() {
    super(5, Orientation.UPRIGHT, true, true);
  }
}
