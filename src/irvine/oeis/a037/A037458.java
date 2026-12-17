package irvine.oeis.a037;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A037458 a(1)=1; for n &gt; 1, a(n) = n - a(n-floor(sqrt(n))).
 * @author Sean A. Irvine
 */
public class A037458 extends CachedSequence {

  /** Construct the sequence. */
  public A037458() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 1 ? Z.ONE : Z.valueOf(n).subtract(a(n - Functions.SQRT.i(n)));
  }
}
