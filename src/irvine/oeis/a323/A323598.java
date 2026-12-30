package irvine.oeis.a323;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A323598 "Word binomial coefficient" for (x|y) where y is the first n symbols of the Thue-Morse sequence (A010060) and x is the first 2n symbols.
 * @author Gregory Morse
 */
public class A323598 extends Sequence0 {

  private Z[] mCounts = {Z.ONE};

  private void append(final int k) {
    mCounts = Arrays.copyOf(mCounts, k + 2);
    mCounts[k + 1] = Z.ZERO;
    for (int j = k; j >= 0; --j) {
      if (Functions.THUE_MORSE.i(k) == Functions.THUE_MORSE.i(j)) {
        mCounts[j + 1] = mCounts[j + 1].add(mCounts[j]);
      }
    }
  }

  @Override
  public Z next() {
    final int n = mCounts.length - 1;
    final Z res = mCounts[n / 2];
    append(n);
    append(n + 1);
    return res;
  }
}
