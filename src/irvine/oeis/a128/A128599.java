package irvine.oeis.a128;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A128599 a(n) = the numerator of the continued fraction [[n/1];[n/2],[n/3],..,[n/n]] = the numerator of [[n/n];[n/(n-1)],[n/(n-2)],..,[n/1]], where [x] is floor(x).
 * @author Gregory Morse
 */
public class A128599 extends Sequence1 {

  protected long mN = 0;

  protected static Q value(final long n, final boolean reverse) {
    Q q = new Q(reverse ? n : 1);
    for (long k = 1; k < n; ++k) {
      q = q.reciprocal().add(n / (reverse ? k + 1 : n - k));
    }
    return q;
  }

  @Override
  public Z next() {
    return value(++mN, false).num();
  }
}
