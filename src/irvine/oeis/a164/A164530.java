package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A164530 a(1)=1. a(n) = the smallest multiple of d(n) that is &gt; a(n-1), where d(n) = the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A164530 extends Sequence1 {

  private final int mIncrement;
  private long mN = 0;
  private Z mA = Z.ONE;

  protected A164530(final int increment) {
    mIncrement = increment;
  }

  /** Construct the sequence. */
  public A164530() {
    this(1);
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      final long d = Functions.SIGMA0.l(mN);
      mA = mA.add(mIncrement + d - 1).divide(d).multiply(d);
    }
    return mA;
  }
}
