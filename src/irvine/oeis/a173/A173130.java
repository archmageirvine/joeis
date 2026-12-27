package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A173130 a(n) = Cosh[(2 n - 1) ArcCosh[n]].
 * @author Gregory Morse
 */
public class A173130 extends Sequence0 {

  private final boolean mSinh;
  private int mN = -1;

  protected A173130(final boolean sinh) {
    mSinh = sinh;
  }

  @Override
  public Z next() {
    Z t = Z.valueOf(++mN);
    Z prev = mSinh ? t.negate() : t;
    // Advance the odd multiples using twice the hyperbolic cosine of twice the argument.
    final Z factor = t.square().multiply(4).add(mSinh ? 2 : -2);
    for (int k = 1; k < mN; ++k) {
      final Z next = factor.multiply(t).subtract(prev);
      prev = t;
      t = next;
    }
    return t;
  }

  /** Construct the sequence. */
  public A173130() {
    this(false);
  }
}
