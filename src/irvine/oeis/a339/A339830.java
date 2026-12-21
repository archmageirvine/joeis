package irvine.oeis.a339;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A339830 Number of bicolored trees on n unlabeled nodes such that black nodes are not adjacent to each other.
 * @author Gregory Morse
 */
public class A339830 extends AbstractSequence {

  private final boolean mRooted;
  private final boolean mIndependent;
  private final boolean mDominating;
  private final List<Z> mBlack = new ArrayList<>();
  private final List<Z> mRoot = new ArrayList<>();
  private final List<Z> mPending = new ArrayList<>();
  private final EulerTransform mAtBlack;
  private final EulerTransform mAtWhite;
  private final EulerTransform mNoBlack;
  private int mN;

  // A pending white root still requires a black parent.
  protected A339830(final boolean rooted, final boolean independent, final boolean dominating) {
    super(rooted ? 1 : 0);
    mRooted = rooted;
    mIndependent = independent;
    mDominating = dominating;
    mN = getOffset() - 1;
    mBlack.add(Z.ZERO);
    mRoot.add(Z.ZERO);
    mPending.add(Z.ZERO);
    mAtBlack = new EulerTransform(1, new LambdaSequence(1, k -> {
      final int i = k.intValue();
      return mRoot.get(i).add(mPending.get(i)).subtract(mIndependent ? mBlack.get(i) : Z.ZERO);
    }), Z.ONE);
    mAtWhite = new EulerTransform(1, new LambdaSequence(1, k -> mRoot.get(k.intValue())), Z.ONE);
    mNoBlack = new EulerTransform(1, new LambdaSequence(1, k -> mRoot.get(k.intValue()).subtract(mBlack.get(k.intValue()))), Z.ONE);
  }

  /** Construct the sequence. */
  public A339830() {
    this(false, true, false);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z black = mAtBlack.next();
    final Z pending = mDominating ? mNoBlack.next() : Z.ZERO;
    final Z rooted = black.add(mAtWhite.next()).subtract(pending);
    mBlack.add(black);
    mPending.add(pending);
    mRoot.add(rooted);
    if (mRooted) {
      return rooted;
    }
    // Dissymmetry: subtract ordered edge-rootings and add unordered ones.
    Z pairs = Z.ZERO;
    for (int j = 1; j < mN; ++j) {
      final int k = mN - j;
      pairs = pairs.add(mRoot.get(j).multiply(mRoot.get(k)));
      if (mIndependent) {
        pairs = pairs.subtract(mBlack.get(j).multiply(mBlack.get(k)));
      }
      if (mDominating) {
        pairs = pairs.add(mBlack.get(j).multiply(mPending.get(k)).multiply2());
      }
    }
    if ((mN & 1) == 0) {
      pairs = pairs.subtract(mRoot.get(mN / 2));
      if (mIndependent) {
        pairs = pairs.add(mBlack.get(mN / 2));
      }
    }
    return rooted.subtract(pairs.divide2());
  }
}
