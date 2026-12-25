package irvine.oeis.a317;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A317240 Number of representations of n of the form 1 + p1 * (1 + p2* ... * (1 + p_j)...), where [p1, ..., p_j] is a (possibly empty) list of (not necessarily distinct) primes.
 * @author Gregory Morse
 */
public class A317240 extends Sequence1 {

  private final List<Z> mCounts = new ArrayList<>(List.of(Z.ZERO));

  @Override
  public Z next() {
    final int n = mCounts.size();
    Z total = Z.ONE;
    if (n > 1) {
      total = Z.ZERO;
      for (final Z p : Jaguar.factor(n - 1).toZArray()) {
        total = total.add(mCounts.get((n - 1) / p.intValueExact()));
      }
    }
    mCounts.add(total);
    return total;
  }
}
