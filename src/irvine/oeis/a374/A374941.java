package irvine.oeis.a374;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A374941 a(n) = (sum of proper prime factors of n) + Sum_{d = proper composite factor of n} a(d).
 * @author Gregory Morse
 */
public class A374941 extends Sequence1 {

  private final List<Z> mValues = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mValues.size() + 1;
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValueExact();
      if (k > 1 && k < n) {
        final Z value = mValues.get(k - 1);
        sum = sum.add(value.isZero() ? d : value);
      }
    }
    mValues.add(sum);
    return sum;
  }
}
