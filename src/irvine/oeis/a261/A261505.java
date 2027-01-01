package irvine.oeis.a261;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A261505 Numerator of Product_{k=1..n} (2k/(2k+1))^((-1)^A000120(k)).
 * @author Gregory Morse
 */
public class A261505 extends Sequence1 {

  private final boolean mNumerator;
  private long mN = 0;
  private Q mProd = Q.ONE;

  protected A261505(final boolean numerator) {
    mNumerator = numerator;
  }

  /** Construct the sequence. */
  public A261505() {
    this(true);
  }

  @Override
  public Z next() {
    final long k = 2 * ++mN;
    final Q q = new Q(k, k + 1);
    mProd = (Long.bitCount(mN) & 1) == 0 ? mProd.multiply(q) : mProd.divide(q);
    return mNumerator ? mProd.num() : mProd.den();
  }
}
