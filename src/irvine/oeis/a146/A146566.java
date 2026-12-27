package irvine.oeis.a146;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A146566 Numbers k such that k*sigma_0(k) is divisible by (k - sigma_0(k)).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A146566 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param plus add rather than subtract the divisor count
   * @param sigma use the divisor sum rather than the number itself
   */
  protected A146566(final boolean plus, final boolean sigma) {
    super(1, FINITE, new Z[0]);
    // Writing d = tau(k), the denominator must divide d^2. Hence
    // k <= d^2 + d and k < 8000 since d < 4*cuberoot(k) (see A146747).
    for (int k = 1; k < 8000; ++k) {
      final int d = Functions.SIGMA0.i(k);
      final int denominator = (sigma ? Functions.SIGMA1.i(k) : k) + (plus ? d : -d);
      if (denominator != 0 && d * d % denominator == 0) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A146566() {
    this(false, false);
  }
}
