package irvine.oeis.a034;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A034697 a(1)=1, a(n)= 1 + Sum a(p), p prime, p | n-1.
 * @author Sean A. Irvine
 */
public class A034697 extends CachedSequence {

  /** Construct the sequence. */
  public A034697() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ONE;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      sum = sum.add(a(p));
    }
    return sum;
  }
}
