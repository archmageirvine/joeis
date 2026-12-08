package irvine.oeis.a349;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a099.A099377;

/**
 * A349474 a(n) is the length of the continued fraction of the harmonic mean of the divisors of n.
 * @author Gregory Morse
 */
public class A349474 extends A099377 {

  /** Construct the sequence. */
  public A349474() {
    super();
  }

  @Override
  protected Z select(final Q mean) {
    return Z.valueOf(ContinuedFractionUtils.continuedFraction(mean).size());
  }
}
