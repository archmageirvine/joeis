package irvine.oeis.a355;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a090.A090252;

/**
 * A355893 Let A090252(n) = Product_{i &gt;= 1} prime(i)^e(i); then a(n) is the concatenation, in reverse order, of e_1, e_2, ..., ending at the exponent of the largest prime factor of A090252(n); a(1)=0 by convention.
 * e_1, e_2, ..., ending at the exponent of the largest prime factor of A090252(n); a(1)=0 by convention.
 * @author Gregory Morse
 */
public class A355893 extends AbstractSequence {

  /** Construct the sequence. */
  public A355893() {
    super(1);
  }

  private final Sequence mA = new A090252();
  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(mA.next());
    Z result = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      result = result.add(Z.TEN.pow(Functions.PRIME_PI.l(p) - 1).multiply(fs.getExponent(p)));
    }
    return result;
  }
}
