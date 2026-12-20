package irvine.oeis.a074;
// manually egfu at 2021-12-07 18:55

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A074059 Dimension of the cohomology ring of the moduli space of n-pointed curves of genus 0 satisfying the associativity equations of physics (also known as the WDVV equations).
 * @author Georg Fischer
 */
public class A074059 extends CachedSequence {

  // a(1) = 1; a(n) = a(n-1) + Sum_{k=2..n-1} binomial(n-1,k) * a(k) * a(n-k).
  /** Construct the sequence. */
  public A074059() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.ONE;
    }
    Z sum = a(n - 1);
    for (int k = 2; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n - 1, k).multiply(a(k)).multiply(a(n - k)));
    }
    return sum;
  }
}
