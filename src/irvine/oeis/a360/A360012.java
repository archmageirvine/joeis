package irvine.oeis.a360;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A360012 a(n) is the number of triples (u,v,w) of divisors of n with u/v = v/w, and u &lt; v &lt; w.
 * @author Gregory Morse
 */
public class A360012 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final FactorSequence factors = Jaguar.factor(++mN);
    Z all = Z.ONE;
    Z equal = Z.ONE;
    // At each prime the three exponents must form an arithmetic progression.
    for (final Z p : factors.toZArray()) {
      final long e = 1L + factors.getExponent(p);
      all = all.multiply((e * e + 1) / 2);
      equal = equal.multiply(e);
    }
    return all.subtract(equal).divide2();
  }
}
