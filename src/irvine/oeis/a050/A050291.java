package irvine.oeis.a050;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050291 Number of double-free subsets of {1, 2, ..., n}.
 * @author Sean A. Irvine
 */
public class A050291 extends CachedSequence {

  /** Construct the sequence. */
  public A050291() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    final int k = Long.numberOfTrailingZeros(n);
    return a(n - 1).multiply(Functions.FIBONACCI.z(k + 3)).divide(Functions.FIBONACCI.z(k + 2));
  }
}
