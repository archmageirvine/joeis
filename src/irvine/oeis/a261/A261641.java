package irvine.oeis.a261;

import java.util.BitSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A261641 Number of practical numbers q such that n+(n mod 2)-q and n-(n mod 2)+q are both practical numbers.
 * @author Gregory Morse
 */
public class A261641 extends Sequence1 {

  private final BitSet mPractical = new BitSet();
  private int mN = 0;
  private int mLimit = 0;

  @Override
  public Z next() {
    ++mN;
    final int sum = 2 * mN;
    while (mLimit < sum) {
      if (Predicates.PRACTICAL.is(++mLimit)) {
        mPractical.set(mLimit);
      }
    }
    long count = 0;
    for (int q = mPractical.nextSetBit(1); q >= 0 && q <= mN + (mN & 1) - 1; q = mPractical.nextSetBit(q + 1)) {
      if (mPractical.get(mN + (mN & 1) - q) && mPractical.get(mN - (mN & 1) + q)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
