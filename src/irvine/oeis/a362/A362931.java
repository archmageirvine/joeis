package irvine.oeis.a362;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a120.A120486;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362931 a(n) = number of pairs (i,j) in [1..n] X [1..n] with integral harmonic mean 2*i*j/(i+j).
 * @author Gregory Morse
 */
public class A362931 extends Sequence1 {

  private Z mN = Z.ZERO;
  private Z mCount = Z.ZERO;

  static SimpleTransformSequence geometricMeanCount() {
    return new SimpleTransformSequence(1, new A120486(), (n, k) -> k.multiply2().subtract(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z twiceN = mN.multiply2();
    final FactorSequence fs = new FactorSequence(Jaguar.factor(mN)).square();
    fs.add(Z.TWO, FactorSequence.PRIME);
    long count = 1;
    for (final Z d : fs.divisors()) {
      // For i < n, i+n divides 2*i*n if and only if it divides 2*n^2.
      if (d.compareTo(mN) > 0 && d.compareTo(twiceN) < 0) {
        count += 2;
      }
    }
    mCount = mCount.add(count);
    return mCount;
  }
}
