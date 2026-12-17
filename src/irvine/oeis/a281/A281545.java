package irvine.oeis.a281;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A281545 Expansion of Sum_{k&gt;=2} x^prime(k)/(1 + x^prime(k)) * Product_{k&gt;=2} (1 + x^prime(k)).
 * @author Gregory Morse
 */
public class A281545 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z[] mParts = new Z[0];
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN >= mParts.length) {
      mParts = new Z[2 * mN];
      Arrays.fill(mParts, Z.ZERO);
      final Z[] counts = new Z[mParts.length];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (int p = 3; p < counts.length; p = (int) mPrime.nextPrime(p)) {
        for (int k = counts.length - 1; k >= p; --k) {
          mParts[k] = mParts[k].add(mParts[k - p]).add(counts[k - p]);
          counts[k] = counts[k].add(counts[k - p]);
        }
      }
    }
    return mParts[mN];
  }
}
