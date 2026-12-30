package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403841 Array read by ascending antidiagonals: A(n,k) = numerator( sigma_{-k}(n) ) with k &gt;= 0.
 * @author Gregory Morse
 */
public class A403841 extends Sequence1 {

  private final boolean mNumerator;
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the sequence.
   * @param numerator return numerators rather than denominators
   */
  protected A403841(final boolean numerator) {
    mNumerator = numerator;
  }

  /** Construct the sequence. */
  public A403841() {
    this(true);
  }

  @Override
  public Z next() {
    if (++mK >= mN) {
      ++mN;
      mK = 0;
    }
    final int n = mN - mK;
    final Q value = new Q(Functions.SIGMA.z(mK, n), Z.valueOf(n).pow(mK));
    return mNumerator ? value.num() : value.den();
  }
}
