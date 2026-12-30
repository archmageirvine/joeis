package irvine.oeis.a140;

import java.util.BitSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A140460 a(0) = 2; thereafter a(n) = smallest integer not a multiple of an earlier terms nor a sum of two earlier terms.
 * @author Gregory Morse
 */
public class A140460 extends AbstractSequence {

  private final BitSet mTerms = new BitSet();
  private final BitSet mSums = new BitSet();
  private final boolean mMultipleOfSum;
  private int mN;

  protected A140460(final int offset, final boolean multipleOfSum) {
    super(offset);
    mMultipleOfSum = multipleOfSum;
    mN = multipleOfSum ? 0 : 1;
  }

  /** Construct the sequence. */
  public A140460() {
    this(0, false);
  }

  private boolean forbidden(final int n) {
    final BitSet forbidden = mMultipleOfSum ? mSums : mTerms;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (forbidden.get(d.intValue())) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mSums.nextClearBit(mN + 1);
    } while (forbidden(mN));
    for (int k = mTerms.nextSetBit(0); k >= 0; k = mTerms.nextSetBit(k + 1)) {
      mSums.set(Math.addExact(k, mN));
    }
    mTerms.set(mN);
    return Z.valueOf(mN);
  }
}
