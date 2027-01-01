package irvine.oeis.a217;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A217866 Last time n appears in the first differences of n*log(n): A217865.
 * @author Gregory Morse
 */
public class A217866 extends Sequence1 {

  private final boolean mFirst;
  private long mN = 0;

  protected A217866(final boolean first) {
    mFirst = first;
  }

  /** Construct the sequence. */
  public A217866() {
    this(false);
  }

  private Z height(final Z k, final long s) {
    return CR.valueOf(k).log().multiply(k).floor().subtract(k.multiply(s));
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    // Locate the minimum plateau of floor(k log k) - s*k on the integers.
    final long s = mFirst ? mN - 1 : mN + 1;
    final Z k = s == 1 ? Z.ONE : CR.valueOf(s - 1).exp().floor();
    final Z min = height(k, s).min(height(k.add(1), s));
    Z lo = mFirst ? k.add(1) : Z.ONE;
    Z hi = mFirst ? k.add(1).multiply(4) : k.add(1);
    while (lo.compareTo(hi) < 0) {
      final Z mid = lo.add(hi).divide2();
      if (height(mid, s).equals(min) == mFirst) {
        lo = mid.add(1);
      } else {
        hi = mid;
      }
    }
    return lo.subtract(1);
  }
}
