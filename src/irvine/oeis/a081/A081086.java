package irvine.oeis.a081;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A081086 Smallest partial quotients of an infinite simple continued fraction such that the fractional remainders sum to unity.
 * @author Gregory Morse
 */
public class A081086 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();

  private Q sum(final Q tail) {
    Q x = tail;
    Q sum = x;
    for (int k = mTerms.size() - 1; k >= 0; --k) {
      x = x.add(mTerms.get(k)).reciprocal();
      sum = sum.add(x);
    }
    return sum;
  }

  @Override
  public Z next() {
    // The changes to earlier remainders alternate and decrease in magnitude.
    // Thus sum(t) is increasing and sum(t) - sum(0) is at most t.
    final Q bound = Q.ONE.subtract(sum(Q.ZERO)).reciprocal();
    // The first decrease is at most t divided by the last quotient squared.
    final Z last = mTerms.isEmpty() ? Z.ONE : mTerms.get(mTerms.size() - 1);
    Z lo = bound.subtract(bound.divide(last.square())).floor();
    Z hi = bound.floor().add(1);
    while (lo.add(1).compareTo(hi) < 0) {
      final Z mid = lo.add(hi).divide2();
      if (sum(new Q(Z.ONE, mid)).compareTo(Q.ONE) < 0) {
        hi = mid;
      } else {
        lo = mid;
      }
    }
    mTerms.add(hi);
    return hi;
  }
}
