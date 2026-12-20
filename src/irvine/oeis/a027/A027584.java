package irvine.oeis.a027;

import java.util.Arrays;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A027584 Sequence satisfies T^2(a)=a, where T is defined below.
 * @author Sean A. Irvine
 */
public class A027584 extends Sequence0 {

  private Polynomial<Z> mA = Polynomial.create(0, 1, 2, 3, 4, 5);
  private int mN = 0;

  static Polynomial<Z> specialPartitionTransform(final Polynomial<Z> a, final int n) {
    return specialPartitionTransform(a, n, 2);
  }

  static Polynomial<Z> specialPartitionTransform(final Polynomial<Z> a, final int n, final int modulus) {
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    int prev = 0;
    for (final Z z : a) {
      if (z.compareTo(Z.valueOf(n)) > 0) {
        break;
      }
      final int u = z.intValueExact();
      if (u > prev) {
        // Multiples of the modulus may occur at most once.
        if (u % modulus == 0) {
          for (int j = n; j >= u; --j) {
            counts[j] = counts[j].add(counts[j - u]);
          }
        } else {
          for (int j = u; j <= n; ++j) {
            counts[j] = counts[j].add(counts[j - u]);
          }
        }
        prev = u;
      }
    }
    return Polynomial.create(counts);
  }

  @Override
  public Z next() {
    if (++mN > mA.degree()) {
      mA = specialPartitionTransform(specialPartitionTransform(mA, mN + 1), mN);
    }
    return mA.coeff(mN);
  }
}
