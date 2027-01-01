package irvine.oeis.a331;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A331417 Maximum sum of primes of the parts of an integer partition of n.
 * @author Gregory Morse
 */
public class A331417 extends Sequence0 {

  private final List<Z> mBest = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mBest.size();
    Z best = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      best = best.max(mBest.get(n - k).add(Functions.PRIME.z(k)));
    }
    mBest.add(best);
    return best;
  }
}
