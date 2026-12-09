package irvine.oeis.a103;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A103339 Numerator of the unitary harmonic mean (i.e., the harmonic mean of the unitary divisors) of the positive integer n.
 * integer n.
 * @author Gregory Morse
 */
public class A103339 extends Sequence1 {

  /** Construct the sequence. */
  public A103339() {
    super();
  }

  private long mN = 0;

  protected Z select(final Q mean) {
    return mean.num();
  }

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    return select(new Q(fs.unitarySigma0().multiply(mN), fs.unitarySigma()));
  }
}
