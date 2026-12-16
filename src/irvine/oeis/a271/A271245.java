package irvine.oeis.a271;

import irvine.oeis.TriangularColorPatterns;

/**
 * A271245 Number of nXnXn triangular 0..7 arrays with new values introduced in sequential zero-upwards order and exactly one inverted 2x2x2 triangle having values all different.
 * @author Gregory Morse
 */
public class A271245 extends TriangularColorPatterns {

  /** Construct the sequence. */
  public A271245() {
    super(8, Orientation.INVERTED, false, true);
  }
}
