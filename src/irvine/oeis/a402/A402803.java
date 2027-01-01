package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A402803 Numbers k such that A051903(A276085(k)) &gt; A051903(k), where A051903 is the maximum exponent in the prime factorization, and A276085 is fully additive with a(p) = p#/p.
 * @author Gregory Morse
 */
public class A402803 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402803() {
    super(1, 2, n -> Jaguar.factor(Functions.PRIMORIAL_BASE_LOG.z(n)).maxExponent() > Jaguar.factor(n).maxExponent());
  }
}
