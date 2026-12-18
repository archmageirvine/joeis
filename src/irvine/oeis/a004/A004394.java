package irvine.oeis.a004;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025487;

/**
 * A004394 Superabundant [or super-abundant] numbers: n such that sigma(n)/n &gt; sigma(m)/m for all m &lt; n, sigma(n) being A000203(n), the sum of the divisors of n.
 * @author Sean A. Irvine
 */
public class A004394 extends Sequence1 {

  // For a fixed prime signature, the least representative maximizes sigma(n)/n.
  private final A025487 mCandidates = new A025487();
  private Z mBestN = Z.ONE;
  private Z mBestSigma = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z n = mCandidates.next();
      final Z sigma = Functions.SIGMA1.z(n);
      if (sigma.multiply(mBestN).compareTo(mBestSigma.multiply(n)) > 0) {
        mBestN = n;
        mBestSigma = sigma;
        return n;
      }
    }
  }
}

