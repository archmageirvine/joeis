package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000081;
import irvine.oeis.transform.EulerTransform;
import java.util.ArrayList;
import java.util.List;

/**
 * A253013 a(n) = number of unlabeled rooted trees on n nodes with an even number of endpoints.
 * @author Gregory Morse
 */
public class A253013 extends Sequence1 {
  private final A000081 mTrees = new A000081();
  private final List<Z> mSigned = new ArrayList<>();
  private final boolean mEven;
  private final EulerTransform mForest = new EulerTransform() {
    @Override
    protected Z advance() {
      final Z signed = mSigned.get(mN);
      // On odd-leaf branches the multiset factor is 1/(1+x^d).
      // Rewrite it as (1-x^d)/(1-x^(2d)) before applying the Euler transform.
      if ((mN & 1) != 0) {
        return signed;
      }
      final int half = mN / 2;
      return signed.add(mTrees.a(half).subtract(mSigned.get(half)).divide2());
    }
  };
  private int mN = 0;
  private Z mNext = Z.NEG_ONE;

  /** Construct the sequence. */
  public A253013() {
    this(true);
  }

  /**
   * Choose the parity of the number of leaves.
   * @param even true for even, false for odd
   */
  protected A253013(final boolean even) {
    mEven = even;
    mSigned.add(Z.ZERO);
  }

  @Override
  public Z next() {
    final Z signed = mNext;
    mSigned.add(signed);
    mNext = mForest.next();
    return mTrees.a(++mN).signedAdd(mEven, signed).divide2();
  }
}
