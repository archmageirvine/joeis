package irvine.oeis.a377;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A377151 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 1, a(n) is a multiple or a divisor of a(floor(n/2)).
 * @author Gregory Morse
 */
public class A377151 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size() + 1;
    if (n == 1) {
      mUsed.add(Z.ONE);
      mTerms.add(Z.ONE);
      return Z.ONE;
    }
    final Z parent = mTerms.get(n / 2 - 1);
    Z best = null;
    for (final Z d : Jaguar.factor(parent).divisors()) {
      if (!mUsed.contains(d) && (best == null || d.compareTo(best) < 0)) {
        best = d;
      }
    }
    if (best == null) {
      best = parent;
      do {
        best = best.add(parent);
      } while (mUsed.contains(best));
    }
    mTerms.add(best);
    mUsed.add(best);
    return best;
  }
}
