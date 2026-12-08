package irvine.oeis.a246;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A246277 Column index of n in A246278: a(1) = 0, a(2n) = n, a(2n+1) = a(A064989(2n+1)).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A246277 extends Sequence1 implements DirectSequence {

  private final PrimeShiftFactors mShift = new PrimeShiftFactors(false);
  private long mN = 0;

  @Override
  public Z a(final Z n) {
    if (n.isOne()) {
      return Z.ZERO;
    }
    if (n.isEven()) {
      return n.divide2();
    }
    final FactorSequence fs = Jaguar.factor(n);
    final int r = Functions.PRIME_PI.z(fs.toZArray()[0]).intValueExact();
    // The top entry of the column is obtained by shifting its least
    // prime factor down to 2, and that top entry equals twice the column.
    return mShift.shift(fs, 1 - r).product().divide2();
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
