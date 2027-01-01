package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355391 Position of first appearance of n in A181591 = binomial(bigomega(n), omega(n)).
 * @author Gregory Morse
 */
public class A355391 extends LambdaSequence {

  /** Construct the sequence. */
  public A355391() {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      Z best = Z.ONE.shiftLeft(n);
      // The least integer with r distinct factors and m factors in total
      // is the r-th primorial times 2^(m-r).
      for (long m = 2; m <= n; ++m) {
        for (long r = 1; r <= m / 2; ++r) {
          final int cmp = Binomial.binomial(m, r).compareTo(n);
          if (cmp >= 0) {
            if (cmp == 0) {
              best = best.min(Functions.PRIMORIAL_COUNT.z(r).shiftLeft(m - r));
            }
            break;
          }
        }
      }
      return best;
    });
  }
}
