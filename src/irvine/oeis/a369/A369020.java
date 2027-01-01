package irvine.oeis.a369;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterNumberSequence;

/**
 * A369020 Numbers k such that k and k+1 have the same maximum exponent in their prime factorization.
 * @author Gregory Morse
 */
public class A369020 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A369020() {
    super(1, 1, n -> Jaguar.factor(n).maxExponent() == Jaguar.factor(n + 1).maxExponent());
  }
}
