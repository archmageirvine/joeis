package irvine.oeis.a237;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A237928 Triangular array read by rows.  T(n,k) is the number of n-permutations with k cycles of length one or k cycles of length two, n&gt;=0,0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A237928 extends Triangle {

  // Permutations avoiding cycles of length one, two, or both.
  private static MemoryFunction1<Z> avoiding(final boolean ones, final boolean twos) {
    return new MemoryFunction1<>() {
      @Override
      protected Z compute(final int n) {
        if (n == 0) {
          return Z.ONE;
        }
        // Choose the cycle containing label 1.
        Z sum = Z.ZERO;
        Z choices = Z.ONE;
        for (int j = 1; j <= n; ++j) {
          if ((j != 1 || !ones) && (j != 2 || !twos)) {
            sum = sum.add(choices.multiply(get(n - j)));
          }
          choices = choices.multiply(n - j);
        }
        return sum;
      }
    };
  }

  private final MemoryFunction1<Z> mNoOnes = avoiding(true, false);
  private final MemoryFunction1<Z> mNoTwos = avoiding(false, true);
  private final MemoryFunction1<Z> mNeither = avoiding(true, true);

  @Override
  protected Z compute(final int n, final int k) {
    final Z fixed = Binomial.binomial(n, k).multiply(mNoOnes.get(n - k));
    if (2 * k > n) {
      return fixed;
    }
    final Z pairs = Functions.FALLING_FACTORIAL.z(n, 2 * k).divide(Functions.FACTORIAL.z(k)).shiftRight(k);
    final Z both = 3 * k > n ? Z.ZERO : Binomial.binomial(n - 2 * k, k).multiply(mNeither.get(n - 3 * k));
    return fixed.add(pairs.multiply(mNoTwos.get(n - 2 * k).subtract(both)));
  }
}
