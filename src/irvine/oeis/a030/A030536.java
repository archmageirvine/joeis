package irvine.oeis.a030;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A030536 Expansion of Molien series for 32-D extraspecial group 2^{1+2*5}.
 * @author Gregory Morse
 */
public class A030536 extends Sequence0 {

  private final int mDim;
  private int mN = -1;

  /**
   * Construct the even-degree Molien series for the plus type.
   * @param dimension representation dimension
   */
  protected A030536(final int dimension) {
    mDim = dimension;
  }

  /** Construct the sequence. */
  public A030536() {
    this(32);
  }

  @Override
  public Z next() {
    ++mN;
    // Modulo the center, nonidentity elements have equal multiplicities
    // of either +1 and -1, or +i and -i. The difference of the two
    // class counts is dim-1, by summing (-1)^(a.b) over binary pairs.
    final long pairs = (long) mDim * mDim;
    final long weight = (mN & 1) == 0 ? pairs - 1 : mDim - 1;
    return Binomial.binomial(2L * mN + mDim - 1, 2L * mN)
      .add(Binomial.binomial(mN + mDim / 2L - 1, mN).multiply(weight)).divide(pairs);
  }
}
