package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a213.A213714;
import irvine.oeis.a213.A213730;

/**
 * A218787 a(n) = A014486-index for the n-th tendril of infinite beanstalk (A213730(n)), with the "lesser numbers to the left side" construction.
 * @author Gregory Morse
 */
public class A218787 extends Sequence1 {

  private final Sequence mRoots = new A213730().skip(1);
  private final boolean mMirror;

  protected A218787(final boolean mirror) {
    mMirror = mirror;
  }

  /** Construct the sequence. */
  public A218787() {
    this(false);
  }

  private Z tree(final long n) {
    final long k = A213714.inverse(n);
    if (k == 0) {
      return Z.ZERO;
    }
    final Z left = tree(2 * k + (mMirror ? 1 : 0));
    final Z right = tree(2 * k + (mMirror ? 0 : 1));
    // The balanced word of a pair is 1, left, 0, right.
    return left.setBit(left.bitLength()).shiftLeft(1L + right.bitLength()).add(right);
  }

  protected Z nextTree() {
    return tree(mRoots.next().longValueExact());
  }

  @Override
  public Z next() {
    return CatalanTreeRanks.rank(nextTree());
  }
}
