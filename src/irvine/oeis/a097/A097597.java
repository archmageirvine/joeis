package irvine.oeis.a097;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A097597 Number of permutations of [n] with no increasing runs of even length.
 * @author Gregory Morse
 */
public class A097597 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();
  private final List<Z> mFibonacci = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    mFibonacci.add(Functions.FIBONACCI.z(n));
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    Z binomial = Z.ONE;
    // The inverse e.g.f. has nth coefficient (-1)^n F(n) for n > 0.
    for (int k = 1; k <= n; ++k) {
      binomial = binomial.multiply(n - k + 1).divide(k);
      final Z term = binomial.multiply(mFibonacci.get(k)).multiply(mTerms.get(n - k));
      sum = (k & 1) == 0 ? sum.subtract(term) : sum.add(term);
    }
    mTerms.add(sum);
    return sum;
  }
}
