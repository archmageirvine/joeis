package irvine.oeis.a005;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A005375 a(0) = 0; a(n) = n - a(a(a(a(n-1)))) for n &gt; 0.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A005375 extends Sequence0 implements DirectSequence {

  private final List<Integer> mTerms = new ArrayList<>();
  private final int mDepth;
  private int mN = -1;

  protected A005375(final int depth) {
    mDepth = depth;
    mTerms.add(0);
  }

  /** Construct the sequence. */
  public A005375() {
    this(4);
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    while (mTerms.size() <= index) {
      int k = mTerms.size() - 1;
      for (int j = 0; j < mDepth; ++j) {
        k = mTerms.get(k);
      }
      mTerms.add(mTerms.size() - k);
    }
    return Z.valueOf(mTerms.get(index));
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
