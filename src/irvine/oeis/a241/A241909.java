package irvine.oeis.a241;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A241909 Self-inverse permutation of natural numbers: a(1)=1, a(p_i) = 2^i, and if n = p_i1 * p_i2 * p_i3 * ... * p_{ik-1} * p_ik, where p's are primes, with their indexes are sorted into nondescending order: i1 &lt;= i2 &lt;= i3 &lt;= ... &lt;= i_{k-1} &lt;= ik, then a(n) = 2^(i1-1) * 3^(i2-i1) * 5^(i3-i2) * ... * p_k^(1+(ik-i_{k-1})). Here k = A001222(n) and ik = A061395(n).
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
