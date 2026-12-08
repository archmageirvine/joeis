package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A002448 Expansion of Jacobi theta function theta_4(x).
 * @author Sean A. Irvine
 */
public class A002448 extends Sequence0 implements DirectSequence {

  private static final Z NEG_TWO = Z.valueOf(-2);
  private long mN = -1;

  @Override
  public Z next() {
    return a(++mN);
  }

  @Override
  public Z a(final Z n) {
    if (n.isZero()) {
      return Z.ONE;
    }
    final Z s = Functions.SQRT.z(n);
    if (!s.square().equals(n)) {
      return Z.ZERO;
    }
    return n.testBit(0) ? NEG_TWO : Z.TWO;
  }

  @Override
  public Z a(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    final long s = Functions.SQRT.l(n);
    if (s * s != n) {
      return Z.ZERO;
    }
    return (n & 1) == 0 ? Z.TWO : NEG_TWO;
  }

}
