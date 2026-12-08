package irvine.oeis.a241;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A241909 Self-inverse permutation of natural numbers induced by the differences of sorted prime indices.
 * @author Gregory Morse
 */
public class A241909 extends Sequence1 implements DirectSequence {

  private long mN = 0;

  @Override
  public Z a(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    Z result = Functions.PRIME.z(fs.bigOmega());
    int at = 1;
    int previous = 1;
    for (final Z p : fs.toZArray()) {
      final int index = Functions.PRIME_PI.z(p).intValueExact();
      if (index != previous) {
        result = result.multiply(Functions.PRIME.z(at).pow(index - previous));
      }
      at += fs.getExponent(p);
      previous = index;
    }
    return result;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
