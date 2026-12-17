package irvine.oeis.a032;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A032128 Number of dyslexic planted planar trees with n nodes.
 * @author Sean A. Irvine
 */
public class A032128 extends Sequence1 implements DirectSequence {

  private final List<Z> mTerms = new ArrayList<>();
  private final List<Z> mOrdered = new ArrayList<>();
  private final int mShift;
  private int mN = 0;

  protected A032128(final int shift, final int first) {
    mShift = shift;
    mOrdered.add(Z.ONE);
    mTerms.add(Z.ONE);
    mTerms.add(Z.valueOf(first));
    if (shift == 2) {
      mTerms.add(Z.ONE);
    }
  }

  private void advance() {
    final int n = mOrdered.size();
    // Ordered lists with at least two entries, by first part.
    Z lists = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      lists = lists.add(mTerms.get(k).multiply(mOrdered.get(n - k)));
    }
    // A nontrivial palindrome has a nonempty first half and optional center.
    Z fixed = Z.ZERO;
    for (int k = 1; 2 * k <= n; ++k) {
      fixed = fixed.add(mOrdered.get(k).multiply(mTerms.get(n - 2 * k)));
    }
    if (mShift == 0) {
      if (n > 1) {
        mTerms.add(lists.add(fixed).divide2());
      }
    } else {
      mTerms.add(lists.add(fixed).divide2().add(mTerms.get(n)));
    }
    mOrdered.add(lists.add(mTerms.get(n)));
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    while (mTerms.size() <= index) {
      advance();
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

  /** Construct the sequence. */
  public A032128() {
    this(1, 1);
  }
}
