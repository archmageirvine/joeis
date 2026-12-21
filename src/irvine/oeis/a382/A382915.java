package irvine.oeis.a382;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A382915 Number of integer partitions of n having no permutation with all equal run-lengths.
 * @author Gregory Morse
 */
public class A382915 extends LambdaSequence {

  private static Z get(final Z[] p, final int k) {
    return k < 0 ? Z.ZERO : p[k];
  }

  private static Z count(final int n) {
    if (n == 0) {
      return Z.ZERO;
    }
    final Z[] p = new Z[n + 1];
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    Z total = Z.ZERO;
    final Z[] divisors = Jaguar.factor(n).divisors();
    // A strict majority of part d is equivalent to at least one d,
    // pairing each other part with a d. Thus the new parts are >= d,
    // excluding 2d. The majority margin is the number of unpaired d's.
    for (int d = n; d > 0; --d) {
      for (int k = d; k <= n; ++k) {
        p[k] = p[k].add(p[k - d]);
      }
      total = total.add(p[n - d]).subtract(get(p, n - 3 * d));
      // Equal-length runs are possible exactly when dividing all
      // frequencies by their gcd reduces that margin to one.
      for (final Z v : divisors) {
        final int m = v.intValueExact();
        total = total.subtract(get(p, m - d)).add(get(p, m - 2 * d))
          .add(get(p, m - 3 * d)).subtract(get(p, m - 4 * d));
      }
    }
    return total;
  }

  /** Construct the sequence. */
  public A382915() {
    super(0, n -> count(Math.toIntExact(n)));
  }
}
