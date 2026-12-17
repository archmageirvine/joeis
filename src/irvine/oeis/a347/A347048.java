package irvine.oeis.a347;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A347048 Number of even-length ordered factorizations of n with integer alternating product.
 * @author Gregory Morse
 */
public class A347048 extends Sequence1 {

  private final List<Z[]> mCounts = new ArrayList<>();
  {
    mCounts.add(null);
  }

  // Interleave k even-position factors of d and k or k+1 odd-position factors of n/d.
  protected Z count(final Z[] even, final Z[] odd) {
    Z sum = Z.ZERO;
    for (int k = 0; k < Math.min(even.length, odd.length); ++k) {
      sum = sum.add(even[k].multiply(odd[k]));
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mCounts.size();
    final Z[] counts = new Z[Integer.SIZE - Integer.numberOfLeadingZeros(n)];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = n == 1 ? Z.ONE : Z.ZERO;
    final Z[] divisors = Jaguar.factor(n).divisors();
    // Append one factor > 1 to a factorization of a proper divisor.
    for (final Z d : divisors) {
      if (d.intValue() < n) {
        final Z[] prev = mCounts.get(d.intValue());
        for (int k = 0; k < prev.length; ++k) {
          counts[k + 1] = counts[k + 1].add(prev[k]);
        }
      }
    }
    mCounts.add(counts);
    return compute(n, divisors, counts);
  }

  protected Z compute(final int n, final Z[] divisors, final Z[] counts) {
    Z sum = Z.ZERO;
    for (final Z d : divisors) {
      final int v = d.intValue();
      if ((n / v) % v == 0) {
        sum = sum.add(count(mCounts.get(v), mCounts.get(n / v)));
      }
    }
    return sum;
  }
}
