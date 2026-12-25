package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A331897 Positive numbers all of whose divisors are negabinary palindromes (A331891) with a record number of divisors.
 * @author Gregory Morse
 */
public class A331897 extends Sequence1 {

  private final A331896 mCandidates = new A331896();
  private Z mBest = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z candidate = mCandidates.next();
      final Z count = Functions.SIGMA0.z(candidate);
      if (count.compareTo(mBest) > 0) {
        mBest = count;
        return candidate;
      }
    }
  }
}
