package irvine.oeis.a000;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A000081 Number of unlabeled rooted trees with n nodes (or connected functions with a fixed point).
 * @author Sean A. Irvine
 */
public class A000081 extends AbstractSequence {

  /** Construct the sequence. */
  public A000081() {
    this(0);
  }

  /**
   * Constructor with offset.
   * @param offset first index
   */
  public A000081(final int offset) {
    super(offset);
    mOffset = offset;
  }

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private static final class Trees extends EulerTransform {
    @Override
    protected Z advance() {
      // Removing the root leaves a multiset of rooted trees.
      return mN == 1 ? Z.ONE : mBs.get(mN - 1);
    }
  }

  private final Trees mTrees = new Trees();
  private final List<Z> mTerms = new ArrayList<>();
  private final int mOffset;

  protected int size() {
    return mTerms.size();
  }

  /**
   * The generating function of rooted trees, starting at degree zero.
   * @return the series of rooted tree counts
   */
  protected Series<Z> rootedTrees() {
    final A000081 trees = new A000081();
    return new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return n < 0 ? Z.ZERO : trees.a(n);
      }
    };
  }

  protected Polynomial<Z> polynomial() {
    return RING.create(mTerms);
  }

  /**
   * Return the number of rooted trees at the given index.
   * @param n index
   * @return number of trees
   */
  public Z a(final long n) {
    final int k = Math.toIntExact(n - mOffset);
    while (mTerms.size() <= k) {
      mTerms.add(mTerms.isEmpty() ? Z.ZERO : mTerms.size() == 1 ? Z.ONE : mTrees.next());
    }
    return mTerms.get(k);
  }

  @Override
  public Z next() {
    return a((long) mOffset + size());
  }
}
