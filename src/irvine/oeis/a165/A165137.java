package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A165137 a(n) is the number of patterns for n-character papaya words in an infinite alphabet.
 * @author Gregory Morse
 */
public class A165137 extends CachedSequence {

  /** Construct the sequence. */
  public A165137() {
    super(0, (self, index) -> {
      final long n = index.longValueExact();
      if (n == 0) {
        return Z.ONE;
      }
      final long k = n / 2;
      Z sum = (n & 1) == 0
        ? Functions.BELL.z(k).add(Functions.BELL.z(k + 1)).multiply(k)
        : Functions.BELL.z(k + 1).multiply(n);
      for (long d = 1; d <= k; ++d) {
        if (n % d == 0) {
          sum = sum.subtract(self.a(d).multiply(Functions.PHI.l(n / d)));
        }
      }
      return sum;
    });
  }
}
