package irvine.oeis.a372;

import irvine.factor.util.FactorUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064839;

/**
 * A372133 Prime shadow (A181819) with shifted e_i to generate odd numbers, multiplied by 2^(A064839 - 1).
 * @author Gregory Morse
 */
public class A372133 extends Sequence1 {

  private final A064839 mPosition = new A064839();
  private long mN = 0;

  @Override
  public Z next() {
    final long shift = mPosition.next().longValueExact() - 1;
    return ++mN == 1 ? Z.ZERO : FactorUtils.iterate(mN, Z.ONE, (v, p, e) -> v.multiply(Functions.PRIME.z(e + 1))).subtract(2).shiftLeft(shift);
  }
}
