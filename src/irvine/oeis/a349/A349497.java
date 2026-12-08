package irvine.oeis.a349;

import java.util.Collections;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a099.A099377;

/**
 * A349497 a(n) is the smallest element in the continued fraction of the harmonic mean of the divisors of n.
 * @author Gregory Morse
 */
public class A349497 extends A099377 {

  /** Construct the sequence. */
  public A349497() {
    super();
  }

  @Override
  protected Z select(final Q mean) {
    return Collections.min(ContinuedFractionUtils.continuedFraction(mean));
  }
}
