package irvine.oeis.a243;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005117;
import irvine.oeis.a013.A013929;

/**
 * A243344 a(1) = 1, a(2n) = A013929(a(n)), a(2n+1) = A005117(1+a(n)).
 * @author Gregory Morse
 */
public class A243344 extends Sequence1 {

  private final DirectSequence mFree = DirectSequence.create(1, new A005117());
  private final DirectSequence mOther = DirectSequence.create(1, new A013929());
  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final boolean mEvenFree;

  protected A243344(final boolean evenFree) {
    mEvenFree = evenFree;
  }

  /** Construct the sequence. */
  public A243344() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mTerms.size() + 1;
    if (n == 1) {
      mTerms.add(Z.ONE);
    } else {
      final Z parent = mTerms.get(n / 2 - 1);
      mTerms.add(((n & 1) == 0) == mEvenFree ? mFree.a(parent.add(1)) : mOther.a(parent));
    }
    return mTerms.get(n - 1);
  }
}
