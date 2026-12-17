package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A326295 a(n) = decimal concatenation of n,a(n-1),a(n-2),...,a(1).
 * @author Sean A. Irvine
 */
public class A326295 extends CachedSequence {

  /** Construct the sequence. */
  public A326295() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    final StringBuilder sb = new StringBuilder();
    sb.append(n + 1);
    for (int k = n - 1; k >= 0; --k) {
      sb.append(a(k + 1));
    }
    return new Z(sb);
  }
}
