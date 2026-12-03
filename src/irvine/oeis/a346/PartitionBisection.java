package irvine.oeis.a346;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Alternating parts of prime-factor lists and binary-encoded compositions.
 * @author Gregory Morse
 */
final class PartitionBisection {

  private PartitionBisection() { }

  private static FactorSequence factors(final Z n, final boolean odd, final boolean descending) {
    final FactorSequence fs = Jaguar.factor(n);
    final FactorSequence result = new FactorSequence();
    boolean take = odd ^ (descending && (fs.bigOmega() & 1) == 0);
    for (final Z p : fs.toZArray()) {
      final int exponent = fs.getExponent(p);
      final int count = (exponent + (take ? 1 : 0)) / 2;
      if (count > 0) {
        result.add(p, FactorSequence.PRIME, count);
      }
      if ((exponent & 1) != 0) {
        take = !take;
      }
    }
    return result;
  }

  static Z sum(final Z n, final boolean odd, final boolean descending) {
    final FactorSequence fs = factors(n, odd, descending);
    Z sum = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      sum = sum.add(Functions.PRIME_PI.z(p).multiply(fs.getExponent(p)));
    }
    return sum;
  }

  static Z product(final Z n, final boolean odd, final boolean descending) {
    return factors(n, odd, descending).product();
  }

  static Z composition(final Z n, final boolean odd) {
    Z result = Z.ZERO;
    boolean take = odd;
    for (int k = n.bitLength() - 1; k >= 0;) {
      // A part is encoded as a 1 followed by its remaining zero bits.
      final int first = k--;
      while (k >= 0 && !n.testBit(k)) {
        --k;
      }
      if (take) {
        result = result.shiftLeft(first - k).setBit(first - k - 1);
      }
      take = !take;
    }
    return result;
  }
}
