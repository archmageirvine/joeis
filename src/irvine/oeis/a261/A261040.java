package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A261040 Values of c such that the Diophantine equation 5*a + 3*b = c has no solutions in positive integers.
 * @author Georg Fischer, Gregory Morse
 */
public class A261040 extends FiniteSequence {

  /** Construct the sequence. */
  public A261040() {
    super(1, FINITE, new Z[0]);
    // Shift the Frobenius bound by 5+3 for strictly positive coefficients.
    for (int c = 1; c <= 5 * 3; ++c) {
      final int a = 1 + Math.floorMod(2 * c - 1, 3);
      if (5 * a >= c) {
        add(Z.valueOf(c));
      }
    }
  }
}
