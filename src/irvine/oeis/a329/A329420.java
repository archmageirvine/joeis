package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A329420 Numbers all of whose divisors are binary palindromes (A329419) with a record number of divisors.
 * @author Gregory Morse
 */
public class A329420 extends Sequence1 {

  private final Sequence mPalindromes = new A329419();
  private Z mBest = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z n = mPalindromes.next();
      final Z count = Functions.SIGMA0.z(n);
      if (count.compareTo(mBest) > 0) {
        mBest = count;
        return n;
      }
    }
  }
}
