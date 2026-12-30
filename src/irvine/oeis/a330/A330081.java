package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A330081 If the binary expansion of n is (b(1), ..., b(w)), then the binary expansion of a(n) is (b(1), b(3), b(5), ..., b(6), b(4), b(2)).
 * @author Gregory Morse
 */
public class A330081 extends Sequence0 {

  private final boolean mRuns;
  private long mN = -1;

  protected A330081(final boolean runs) {
    mRuns = runs;
  }

  /** Construct the sequence. */
  public A330081() {
    this(false);
  }

  @Override
  public Z next() {
    final String s = Long.toBinaryString(++mN);
    final int[] v = new int[s.length()];
    int len = 0;
    for (int k = 0; k < s.length(); ++k) {
      if (!mRuns) {
        v[len++] = s.charAt(k) - '0';
      } else if (k == 0 || s.charAt(k) != s.charAt(k - 1)) {
        v[len++] = 1;
      } else {
        ++v[len - 1];
      }
    }
    long res = 0;
    for (int k = 0; k < len; ++k) {
      // Odd positions in order, then even positions in reverse.
      final int t = v[2 * k < len ? 2 * k : 2 * (len - k) - 1];
      if (mRuns) {
        res <<= t;
        if ((k & 1) == 0 && mN != 0) {
          res |= (1L << t) - 1;
        }
      } else {
        res = 2 * res + t;
      }
    }
    return Z.valueOf(res);
  }
}
