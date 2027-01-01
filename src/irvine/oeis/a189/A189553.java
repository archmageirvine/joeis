package irvine.oeis.a189;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A189553 Irregular triangle in which row n contains numbers x such that x'=n, where x' denotes the arithmetic derivative (A003415).
 * @author Gregory Morse
 */
public class A189553 extends AbstractSequence {

  private final List<Z> mRow = new ArrayList<>();
  private final Fast mPrimes = new Fast();
  private long mN = 3;
  private int mPos = 0;

  /** Construct the sequence. */
  public A189553() {
    super(4);
  }

  @Override
  public Z next() {
    while (mPos == mRow.size()) {
      mRow.clear();
      mPos = 0;
      ++mN;
      // For x = m*p with p the largest prime factor, solve m + p*m' = n.
      for (long m = 2; m < mN; ++m) {
        final long d = Functions.ARD.l(m);
        if ((mN - m) % d == 0) {
          final long p = (mN - m) / d;
          if (p >= Functions.GPF.l(m) && mPrimes.isPrime(p)) {
            mRow.add(Z.valueOf(m).multiply(p));
          }
        }
      }
      Collections.sort(mRow);
    }
    return mRow.get(mPos++);
  }
}
