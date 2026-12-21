package irvine.oeis.a270;

import java.util.function.LongFunction;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A270746 (r,1)-greedy sequence, where r(k) = 2/e^k.
 * @author Gregory Morse
 */
public class A270746 extends Sequence1 {

  private final LongFunction<CR> mWeight;
  private CR mRemaining = CR.ONE;
  private long mN = 0;

  /**
   * Construct the greedy expansion of one.
   * @param weight positive weights with nonintegral successive ratios
   */
  protected A270746(final LongFunction<CR> weight) {
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A270746() {
    this(n -> CR.TWO.divide(CR.E.pow(n)));
  }

  // The scaled approximation has error strictly less than one unit.
  static Z strictCeiling(final CR ratio) {
    for (int bits = 16; ; bits = Math.multiplyExact(bits, 2)) {
      final Z scaled = ratio.getApprox(-bits);
      if (scaled.signum() > 0 && scaled.getLowestSetBit() < bits) {
        return scaled.shiftRight(bits).add(1);
      }
    }
  }

  @Override
  public Z next() {
    final CR r = mWeight.apply(++mN);
    final Z a = strictCeiling(r.divide(mRemaining));
    mRemaining = mRemaining.subtract(r.divide(a));
    return a;
  }
}
