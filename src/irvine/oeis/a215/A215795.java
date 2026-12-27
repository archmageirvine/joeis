package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A215795 Numbers n such that 2^n-1 is a triangular number (A000217).
 * @author Georg Fischer, Gregory Morse
 */
public class A215795 extends FiniteSequence {

  /** Construct the sequence. */
  public A215795() {
    super(1, FINITE, new Z[0]);
    // By the Ramanujan-Nagell theorem the exponent of 2 in x^2 + 7 is at most 15.
    for (int k = 3; k <= 15; ++k) {
      if (Z.valueOf((1 << k) - 7).isSquare()) {
        add(Z.valueOf(k - 3));
      }
    }
  }
}
