package irvine.oeis.a103;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A103340 Denominator of the unitary harmonic mean (i.e., the harmonic mean of the unitary divisors) of the positive integer n.
 * positive integer n.
 * @author Gregory Morse
 */
public class A103340 extends A103339 {

  /** Construct the sequence. */
  public A103340() {
    super();
  }

  @Override
  protected Z select(final Q mean) {
    return mean.den();
  }
}
