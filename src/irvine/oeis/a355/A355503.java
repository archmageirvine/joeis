package irvine.oeis.a355;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355503 Total number of m-tuples (p_1, p_2, ..., p_m) of Dyck paths of semilength n-m, such that each p_i is never below p_{i-1} for m=0..n.
 * @author Gregory Morse
 */
public class A355503 extends LambdaSequence {

  private static Z sum(final long n) {
    Z result = Z.ONE;
    for (long m = 1; m <= n; ++m) {
      Z p = Z.ONE;
      Z q = Z.ONE;
      for (long i = 1; i < m; ++i) {
        p = p.multiply(Binomial.binomial(2 * n - m + i - 1, m - i));
        q = q.multiply(Binomial.binomial(m + i - 1, m - i));
      }
      result = result.add(p.divide(q));
    }
    return result;
  }

  /** Construct the sequence. */
  public A355503() {
    super(0, A355503::sum);
  }
}
