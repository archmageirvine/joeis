package irvine.oeis.a265;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064413;

/**
 * A265576 LCM-transform of EKG sequence A064413.
 * @author Gregory Morse
 */
public class A265576 extends Sequence1 {

  private final Map<Z, Integer> mExponents = new HashMap<>();
  private final Sequence mSeq;

  /**
   * Successive ratios of prefix LCMs.
   * @param seq underlying positive sequence
   */
  protected A265576(final Sequence seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A265576() {
    this(new A064413());
  }

  @Override
  public Z next() {
    // Keep only the largest exponent of each prime, not the entire LCM.
    final FactorSequence fs = Jaguar.factor(mSeq.next());
    Z ratio = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      final int prev = mExponents.getOrDefault(p, 0);
      if (e > prev) {
        ratio = ratio.multiply(p.pow(e - prev));
        mExponents.put(p, e);
      }
    }
    return ratio;
  }
}
