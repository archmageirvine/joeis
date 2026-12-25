package irvine.oeis.a393;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A393282 Main diagonal of A330942.
 * @author Gregory Morse
 */
public class A393282 extends LambdaSequence {

  private static Z sum(final long n) {
    final int m = Math.toIntExact(Math.multiplyExact(n, n));
    final Z[] d = new Z[m + 1];
    for (int j = 0; j <= m; ++j) {
      d[j] = Binomial.binomial(Binomial.binomial(j, n).add(n - 1), n);
    }
    // Each summand is the leading forward difference of the sampled row.
    Z total = Z.ZERO;
    for (int i = m; i >= 0; --i) {
      total = total.add(d[0]);
      for (int j = 0; j < i; ++j) {
        d[j] = d[j + 1].subtract(d[j]);
      }
    }
    return total;
  }

  /** Construct the sequence. */
  public A393282() {
    super(0, A393282::sum);
  }
}
