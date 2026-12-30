package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a004.A004001;

/**
 * A088491 a(n) = floor(p(n)/p(n-1)), where p(n) = n!/(Product_{j=1..floor(n/2)} A004001(j)).
 * @author Gregory Morse
 */
public class A088491 extends Sequence2 {

  private final A004001 mH = new A004001();
  private final int mLevels;
  private int mN = 1;

  protected A088491(final int levels) {
    mLevels = levels;
  }

  /** Construct the sequence. */
  public A088491() {
    this(1);
  }

  @Override
  public Z next() {
    ++mN;
    long sum = 0;
    for (int k = 1; k <= mLevels; ++k) {
      // Only a new factor at a multiple of 2^k survives cancellation.
      sum += mN % (1 << k) == 0 ? mN / mH.a(mN >> k) : mN;
    }
    return Z.valueOf(sum);
  }
}
