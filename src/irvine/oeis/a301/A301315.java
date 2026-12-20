package irvine.oeis.a301;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A301315 Multiplicative with a(p^e) = prime(p) ^ a(e) (where prime(k) denotes the k-th prime number).
 * @author Sean A. Irvine
 */
public class A301315 extends CachedSequence {

  /** Construct the sequence. */
  public A301315() {
    super(1);
  }

  @Override
  protected Z compute(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z prod = Z.ONE;
    for (final Z p : fs.toZArray()) {
      prod = prod.multiply(Functions.PRIME.z(p).pow(a(fs.getExponent(p))));
    }
    return prod;
  }
}
