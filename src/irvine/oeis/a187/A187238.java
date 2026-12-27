package irvine.oeis.a187;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A187238 Numbers divisible by at least four of their digits, different and &gt;1.
 * @author Gregory Morse
 */
public class A187238 extends Sequence1 {

  private static final int PERIOD = 2520; // lcm(2,...,9)
  private final int mMin;
  private final ArrayList<Integer> mResidues = new ArrayList<>();
  private final int[] mDivisors = new int[PERIOD + 1];
  private long mBase = 0;
  private int mPosition = 0;

  protected A187238(final int min) {
    mMin = min;
    for (int r = 1; r <= PERIOD; ++r) {
      for (int d = 2; d <= 9; ++d) {
        if (r % d == 0) {
          mDivisors[r] |= 1 << d;
        }
      }
      if (Integer.bitCount(mDivisors[r]) >= min) {
        mResidues.add(r);
      }
    }
  }

  /** Construct the sequence. */
  public A187238() {
    this(4);
  }

  @Override
  public Z next() {
    while (true) {
      if (mPosition == mResidues.size()) {
        mPosition = 0;
        mBase += PERIOD;
      }
      final int r = mResidues.get(mPosition++);
      final long n = mBase + r;
      int digits = 0;
      for (long t = n; t > 0; t /= 10) {
        digits |= 1 << (t % 10);
      }
      if (Integer.bitCount(digits & mDivisors[r]) >= mMin) {
        return Z.valueOf(n);
      }
    }
  }
}
