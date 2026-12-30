package irvine.oeis.a344;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A344536 Inverse permutation to A344534.
 * @author Gregory Morse
 */
public class A344536 extends Sequence1 implements DirectSequence {

  private final boolean mTranspose;
  private long mN = 0;

  protected A344536(final boolean transpose) {
    mTranspose = transpose;
  }

  /** Construct the sequence. */
  public A344536() {
    this(false);
  }

  @Override
  public Z a(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z result = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      final long x = Functions.PRIME_PI.l(p) - 1;
      for (int m = fs.getExponent(p); m != 0; m &= m - 1) {
        final int y = Integer.numberOfTrailingZeros(m);
        final long row = x + y;
        result = result.setBit(Math.toIntExact(Math.multiplyExact(row, row + 1) / 2 + (mTranspose ? y : x)));
      }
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
