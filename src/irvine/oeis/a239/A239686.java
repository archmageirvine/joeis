package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A239686 Numbers n such that if n = a U b (where U denotes concatenation) then sigma*(a) + sigma*(b) = abs(sigma*(n) - n), where sigma*(n) is the sum of the anti-divisors of n.
 * @author Gregory Morse
 */
public class A239686 extends FilterNumberSequence {

  /**
   * Construct the sequence.
   * @param difference use the absolute difference instead of the sum
   */
  protected A239686(final boolean difference) {
    super(1, 10, n -> {
      final Z target = Functions.ANTISIGMA1.z(n).subtract(n).abs();
      for (long m = 10; m <= n; m = Math.multiplyExact(m, 10)) {
        final long a = n / m;
        final long b = n % m;
        if (a > 2 && b > 2) {
          final Z x = Functions.ANTISIGMA1.z(a);
          final Z y = Functions.ANTISIGMA1.z(b);
          if ((difference ? x.subtract(y).abs() : x.add(y)).equals(target)) {
            return true;
          }
        }
      }
      return false;
    });
  }

  /** Construct the sequence. */
  public A239686() {
    this(false);
  }
}
