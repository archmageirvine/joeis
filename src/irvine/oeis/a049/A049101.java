package irvine.oeis.a049;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A049101 Numbers m such that m divides (product of digits of m) * (sum of digits of m).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A049101 extends FiniteSequence {

  private static void search(final TreeSet<Z> solutions, final int ratio, final int d, final int sum, final Z product, final Z place) {
    // Enumerate multisets in decreasing order. Any permutation is >= d * place.
    final Z t = product.multiply(sum);
    final Z lower = place.multiply(d);
    if (t.compareTo(lower) < 0 && d * (sum + d) <= 10 * sum) {
      // Appending e <= d multiplies t/lower by d * (sum + e) / (10 * sum) <= 1.
      return;
    }
    final int max = ratio == 0 ? t.divide(lower).intValueExact() : ratio;
    for (int k = Math.max(1, ratio); k <= max; ++k) {
      if (t.mod(k) == 0) {
        final Z n = t.divide(k);
        if (Functions.DIGIT_SUM.i(n) == sum && Functions.DIGIT_PRODUCT.z(n).equals(product)) {
          solutions.add(n);
        }
      }
    }
    final Z next = place.multiply(10);
    for (int e = 1; e <= d; ++e) {
      search(solutions, ratio, e, sum + e, product.multiply(e), next);
    }
  }

  protected A049101(final int ratio) {
    super(1, FINITE, new Z[0]);
    if (ratio > 0) {
      add(Z.ZERO);
    }
    final TreeSet<Z> solutions = new TreeSet<>();
    for (int d = 1; d <= 9; ++d) {
      search(solutions, ratio, d, d, Z.valueOf(d), Z.ONE);
    }
    for (final Z n : solutions) {
      add(n);
    }
  }

  /** Construct the sequence. */
  public A049101() {
    this(0);
  }
}
