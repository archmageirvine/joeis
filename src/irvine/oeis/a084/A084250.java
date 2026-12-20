package irvine.oeis.a084;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A084250 Let a(1) = 1; for n&gt;1, let a(n) be smallest positive integer distinct from all earlier terms such that exp(Sum_{n&gt;=1} a(n)*x^n/n) has integer coefficients (cf. A084251).
 * @author Sean A. Irvine
 */
public class A084250 extends AbstractSequence {

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();
  private final LongDynamicBooleanArray mUsed = new LongDynamicBooleanArray();
  private long mLeastUnused = 1;
  private int mN;

  protected A084250(final int offset) {
    super(offset);
    mN = offset - 1;
    mA.add(Z.ZERO);
    mB.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A084250() {
    this(1);
  }

  protected Z select(final Z a, final Z b) {
    return a;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Logarithmic differentiation gives n*b(n) = a(n) + sum a(k)*b(n-k).
    Z sum = Z.ZERO;
    for (int k = 1; k < mN; ++k) {
      sum = sum.add(mA.get(k).multiply(mB.get(mN - k)));
    }
    while (mUsed.isSet(mLeastUnused)) {
      ++mLeastUnused;
    }
    long k = mLeastUnused + sum.add(mLeastUnused).negate().mod(Z.valueOf(mN)).longValueExact();
    while (mUsed.isSet(k)) {
      k += mN;
    }
    mUsed.set(k);
    final Z a = Z.valueOf(k);
    final Z b = sum.add(a).divide(mN);
    mA.add(a);
    mB.add(b);
    return select(a, b);
  }
}
