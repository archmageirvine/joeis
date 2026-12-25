package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A353381 Number of divisors of n not in A353355.
 * @author Gregory Morse
 */
public class A353381 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    Z[] counts = {Z.ONE, Z.ZERO, Z.ZERO};
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      final int sign = (Functions.PRIME_PI.l(p) & 1) == 1 ? 1 : 2;
      final Z[] next = new Z[3];
      // Exponents 2 mod 3 give a zero Eisenstein factor. Exponents 0
      // and 1 mod 3 contribute respectively 1 and a signed root of unity.
      for (int j = 0; j < next.length; ++j) {
        next[j] = counts[j].multiply(e / 3 + 1)
          .add(counts[(j + 3 - sign) % 3].multiply((e + 2) / 3));
      }
      counts = next;
    }
    return counts[1].add(counts[2]);
  }
}
