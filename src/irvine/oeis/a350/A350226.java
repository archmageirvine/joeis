package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A350226 a(n) is the length of the longest sequence of distinct numbers in arithmetic progression in the interval 0..n, ending with n and where the Thue-Morse sequence (A010060) is constant.
 * @author Gregory Morse
 */
public class A350226 extends Sequence0 {

  private final boolean mStep;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param step select the least maximizing step instead of the length
   */
  protected A350226(final boolean step) {
    mStep = step;
  }

  /** Construct the sequence. */
  public A350226() {
    this(false);
  }

  @Override
  public Z next() {
    final int parity = Integer.bitCount(++mN) & 1;
    int best = 1;
    int step = 1;
    for (int d = 1; d <= mN / best; ++d) {
      int length = 1;
      for (int j = mN - d; j >= 0 && (Integer.bitCount(j) & 1) == parity; j -= d) {
        ++length;
      }
      if (length > best) {
        best = length;
        step = d;
      }
    }
    return Z.valueOf(mStep ? step : best);
  }
}
