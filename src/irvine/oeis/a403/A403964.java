package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403964 a(n) = n# * Sum_{k=0..n-1} Bernoulli(k, 1), where n# is the primorial A034386(n).
 * @author Gregory Morse
 */
public class A403964 extends Sequence0 {

  private final boolean mWeighted;
  private final boolean mAtOne;
  private int mN = -1;
  private Q mSum = Q.ZERO;

  /**
   * Construct the sequence.
   * @param weighted weight summands by their primorials
   * @param atOne evaluate the Bernoulli polynomials at 1 instead of 0
   */
  protected A403964(final boolean weighted, final boolean atOne) {
    mWeighted = weighted;
    mAtOne = atOne;
  }

  /** Construct the sequence. */
  public A403964() {
    this(false, true);
  }

  @Override
  public Z next() {
    final Z primorial = Functions.PRIMORIAL.z(++mN);
    final Z result = mSum.multiply(primorial).toZ();
    final Q b = mAtOne && mN == 1 ? Q.HALF : Functions.BERNOULLI.q(mN);
    mSum = mSum.add(mWeighted ? b.multiply(primorial) : b);
    return result;
  }
}
