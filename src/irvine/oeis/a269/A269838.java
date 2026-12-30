package irvine.oeis.a269;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A269838 a(1)=1, then a(n) is the smallest unused multiple of a(A062050(n-1)).
 * @author Gregory Morse
 */
public class A269838 extends LeastUnusedMultipleSequence {

  private final List<Z> mTerms = new ArrayList<>();
  private final boolean mPowers;

  protected A269838(final boolean powers) {
    super(1);
    mPowers = powers;
    mTerms.add(Z.ONE);
  }

  @Override
  protected boolean used(final Z n) {
    return (mPowers && n.bitCount() == 1) || super.used(n);
  }

  /** Construct the sequence. */
  public A269838() {
    this(false);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final int n = mTerms.size() + 1;
    final Z t;
    if (mPowers && Integer.bitCount(n) == 1) {
      t = Z.valueOf(n);
    } else {
      final int k = n - 1 - Integer.highestOneBit(mPowers ? n : n - 1);
      t = multiple(mTerms.get(k));
    }
    mTerms.add(t);
    return t;
  }
}
