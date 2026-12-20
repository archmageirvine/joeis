package irvine.oeis.a072;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A072665 Center of smallest run of 2n+1 consecutive numbers with exactly n+1,n,...,2,1,2,...,n,n+1 distinct prime factors, respectively.
 * @author Georg Fischer
 */
public class A072665 extends LambdaSequence {

  /** Construct the sequence. */
  public A072665() {
    super(0, n -> {
      for (Z k = Z.valueOf(n + 2); ; k = k.add(1)) {
        long j = 0;
        while (j <= n && Functions.OMEGA.l(k.subtract(j)) == j + 1 && (j == 0 || Functions.OMEGA.l(k.add(j)) == j + 1)) {
          ++j;
        }
        if (j > n) {
          return k;
        }
      }
    });
  }
}
