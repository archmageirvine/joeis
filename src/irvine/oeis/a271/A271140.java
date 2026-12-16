package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271140 Number of nXnXn triangular 0..5 arrays with new values introduced in sequential zero-upwards order and exactly one 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271140 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271140() {
    super(6, Orientation.BOTH, false, true);
  }
}
