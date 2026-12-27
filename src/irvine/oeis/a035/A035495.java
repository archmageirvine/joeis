package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a047.A047996;

/**
 * A035495 Number of musical scales consisting of n notes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A035495 extends FiniteSequence {

  private static Z[] row() {
    final A047996 triangle = new A047996();
    triangle.skip(12 * 13 / 2);
    final Z[] row = new Z[13];
    for (int k = 0; k < row.length; ++k) {
      row[k] = triangle.next();
    }
    return row;
  }

  /** Construct the sequence. */
  public A035495() {
    super(0, FINITE, row());
  }
}
