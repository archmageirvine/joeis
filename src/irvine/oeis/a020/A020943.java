package irvine.oeis.a020;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * A020943 a(2n+1) = |a(2n) - a(2n-1)|, a(2n) = a(n) + a(n-1).
 * @author Sean A. Irvine
 */
public class A020943 extends AbstractSequence implements DirectSequence {

  private final List<Z> mTerms = new ArrayList<>();
  private int mN = 0;

  protected A020943(final Z first) {
    super(1);
    mTerms.add(first);
    mTerms.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A020943() {
    this(Z.ZERO);
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n) - 1;
    while (mTerms.size() <= index) {
      final int k = mTerms.size();
      mTerms.add((k & 1) == 0
        ? mTerms.get(k - 1).subtract(mTerms.get(k - 2)).abs()
        : mTerms.get(k / 2).add(mTerms.get(k / 2 - 1)));
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
