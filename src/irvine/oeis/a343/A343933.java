package irvine.oeis.a343;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343933 a(n) = (Sum_{k=1..n} (-k)^k) mod n.
 * @author Gregory Morse
 */
public class A343933 extends LambdaSequence {

  private static Z sum(final long n) {
    long result = 0;
    for (long k = 1; k < n; ++k) {
      final long base = (k & 1) == 0 ? k : n - k;
      final long term = LongUtils.modPow(base, k, n);
      result = result >= n - term ? result - (n - term) : result + term;
    }
    return Z.valueOf(result);
  }

  /** Construct the sequence. */
  public A343933() {
    super(1, A343933::sum);
  }
}
