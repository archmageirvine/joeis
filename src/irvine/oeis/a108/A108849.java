package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001597;
import java.util.TreeSet;

/**
 * A108849 Semiprimes whose digit reversal is a nontrivial power.
 * @author Gregory Morse
 */
public class A108849 extends Sequence1 {

  private final Sequence mSeq;
  private final int mShift;
  private final TreeSet<Z> mTerms = new TreeSet<>();
  private Z mLimit = Z.ONE;
  private Z mNext;

  protected A108849(final Sequence seq, final int shift) {
    mSeq = seq;
    mShift = shift;
  }

  /** Construct the sequence. */
  public A108849() {
    this(new A001597(), 0);
  }

  @Override
  public Z next() {
    if (mNext == null) {
      mNext = mSeq.next().subtract(mShift);
    }
    while (mTerms.isEmpty()) {
      // The only semiprime ending in zero is 10, which satisfies neither condition.
      mLimit = mLimit.multiply(10);
      while (mNext.compareTo(mLimit) < 0) {
        if (mNext.signum() > 0 && mNext.mod(10) != 0) {
          final Z n = Functions.REVERSE.z(mNext);
          if (Predicates.SEMIPRIME.is(n)) {
            mTerms.add(n);
          }
        }
        mNext = mSeq.next().subtract(mShift);
      }
    }
    return mTerms.pollFirst();
  }
}
