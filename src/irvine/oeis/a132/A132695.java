package irvine.oeis.a132;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A132695 G.f. A(x) satisfies: a(n+1) = [x^n] A(x)^(2^n) for n&gt;=0, with a(0)=1.
 * @author Gregory Morse
 */
public class A132695 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final int mBase;
  private final int mScale;
  private final int mDivisor;

  /**
   * Construct the sequence with exponent scale * base^n / divisor.
   * @param base exponential base
   * @param scale numerator of the multiplier
   * @param divisor denominator of the multiplier
   */
  protected A132695(final int base, final int scale, final int divisor) {
    mBase = base;
    mScale = scale;
    mDivisor = divisor;
  }

  /** Construct the sequence. */
  public A132695() {
    this(2, 1, 1);
  }

  @Override
  public Z next() {
    final int n = mA.size() - 1;
    if (n <= 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // Taking [x^n] turns dilation by base^k into the factor (base^n)^k.
    final Z exponent = Z.valueOf(mBase).pow(n).multiply(mScale).divide(mDivisor);
    final Z t = SeriesRing.SZ.powE(SeriesRing.SZ.create(mA), exponent).coeff(n);
    mA.add(t);
    return t;
  }
}
