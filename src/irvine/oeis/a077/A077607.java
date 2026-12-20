package irvine.oeis.a077;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A077607 Convolutory inverse of the factorial sequence.
 * @author Georg Fischer
 */
public class A077607 extends CachedSequence {

  // a(n) = -n!*a(1)-(n-1)!*a(2)-...-2!*a(n-1), with a(1)=1.

  /** Construct the sequence. */
  public A077607() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    return Integers.SINGLETON.sum(1, n - 1, k -> Functions.FACTORIAL.z(n + 1 - k).multiply(a(k))).negate();
  }
}
