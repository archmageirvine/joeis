package irvine.oeis.a323;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.PairSumSequence;
import irvine.oeis.a003.A003586;

/**
 * A323047 Numbers that are not the sum of three (or fewer) 3-smooth numbers.
 * @author Gregory Morse
 */
public class A323047 extends A323046 {

  private final A003586 mSmooth = new A003586();
  private final PairSumSequence mPairs = new PairSumSequence(new A003586());
  private final Set<Z> mSums = new HashSet<>();
  private final Set<Z> mTerms = new HashSet<>();
  private Z mPair = mPairs.next();
  private Z mTerm = mSmooth.next();

  @Override
  public Z next() {
    while (true) {
      final Z n = super.next();
      while (mPair.compareTo(n) < 0) {
        mSums.add(mPair);
        mPair = mPairs.next();
      }
      while (mTerm.compareTo(n) < 0) {
        mTerms.add(mTerm);
        mTerm = mSmooth.next();
      }
      if (mTerms.stream().noneMatch(k -> mSums.contains(n.subtract(k)))) {
        return n;
      }
    }
  }
}
