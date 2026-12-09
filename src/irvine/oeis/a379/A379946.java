package irvine.oeis.a379;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A379946 Irregular triangle read by rows: T(n, k) is the denominator of the harmonic mean of all positive divisors of n except the k-th of them.
 * of n except the k-th of them.
 * @author Gregory Morse
 */
public class A379946 extends A379945 {

  /** Construct the sequence. */
  public A379946() {
    super();
  }

  @Override
  protected Z select(final Q mean) {
    return mean.den();
  }
}
