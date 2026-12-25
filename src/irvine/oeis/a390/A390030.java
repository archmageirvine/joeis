package irvine.oeis.a390;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;

/**
 * A390030 Number of perfect overpartitions of n.
 * @author Gregory Morse
 */
public class A390030 extends Sequence0 {

  private final ArrayList<Z> mCounts = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mCounts.size() + 1;
    Z total = n == 1 ? Z.ONE : Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.equals(Z.ONE)) {
        final Z value = mCounts.get(n / d.intValueExact() - 1);
        total = total.add(d.equals(Z.TWO) ? value.multiply2() : value);
      }
    }
    mCounts.add(total);
    return total;
  }
}
