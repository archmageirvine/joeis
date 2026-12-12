package irvine.oeis.a349;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349052 Number of weakly alternating compositions of n.
 * @author Gregory Morse
 */
public class A349052 extends Sequence0 {
  private final List<Z[]> mUpSuffix = new ArrayList<>();
  private final List<Z[]> mDownPrefix = new ArrayList<>();
  private final boolean mWeak;
  private int mN = -1;

  /** Construct the sequence. */
  public A349052() {
    this(true);
  }

  /**
   * Construct the count of alternating compositions.
   * @param weak whether consecutive equal parts are allowed
   */
  protected A349052(final boolean weak) {
    mWeak = weak;
    mUpSuffix.add(new Z[] {Z.ZERO});
    mDownPrefix.add(new Z[] {Z.ZERO});
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[] up = new Z[mN + 2];
    final Z[] down = new Z[mN + 1];
    final int gap = mWeak ? 0 : 1;
    down[0] = Z.ZERO;
    up[mN + 1] = Z.ZERO;
    for (int k = 1; k < mN; ++k) {
      final int rest = mN - k;
      up[k] = mDownPrefix.get(rest)[Math.min(rest, k - gap)];
      down[k] = mUpSuffix.get(rest)[Math.min(rest + 1, k + gap)];
      down[k] = down[k].add(down[k - 1]);
    }
    up[mN] = Z.ONE;
    down[mN] = down[mN - 1].add(1);
    for (int k = mN - 1; k >= 1; --k) {
      up[k] = up[k].add(up[k + 1]);
    }
    mUpSuffix.add(up);
    mDownPrefix.add(down);
    // A constant composition is the only one with both alternating signs.
    return up[1].add(down[mN]).subtract(mWeak ? Functions.SIGMA0.z(mN) : Z.ONE);
  }
}
