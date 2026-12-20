package irvine.oeis.a082;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A082814 Values of m associated with A082813.
 * @author Georg Fischer
 */
public class A082814 extends Sequence1 {

  private long mN = 3;
  private final boolean mReturnIndex;

  /**
   * Construct the sequence.
   * @param returnIndex return the index rather than the prime
   */
  protected A082814(final boolean returnIndex) {
    mReturnIndex = returnIndex;
  }

  /** Construct the sequence. */
  public A082814() {
    this(true);
  }

  @Override
  public Z next() {
    while (true) {
      final FactorSequence fs = Jaguar.factor(++mN);
      if (fs.omega() > 1) {
        Z sum = Z.ZERO;
        for (final Z p : fs.toZArray()) {
          sum = sum.add(p.pow(mN).multiply(fs.getExponent(p)));
        }
        if (sum.isProbablePrime()) {
          return mReturnIndex ? Z.valueOf(mN) : sum;
        }
      }
    }
  }
}
