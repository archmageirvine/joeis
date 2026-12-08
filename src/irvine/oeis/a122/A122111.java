package irvine.oeis.a122;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A122111 Self-inverse permutation of the positive integers induced by partition enumeration in A112798 and partition conjugation.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A122111 extends Sequence1 implements DirectSequence {

  private long mN = 0;

  @Override
  public Z a(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    long remaining = fs.bigOmega();
    int from = 0;
    Z result = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int to = Functions.PRIME_PI.z(p).intValueExact();
      // The conjugate has one part of size remaining for each column
      // between the previous and current distinct part lengths.
      result = result.multiply(Functions.PRIME.z(remaining).pow(to - from));
      remaining -= fs.getExponent(p);
      from = to;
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
