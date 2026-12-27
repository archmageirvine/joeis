package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A143480 a(1)=1. a(n) is the smallest positive multiple of n such that phi(a(n)) &gt; phi(a(n-1)), where phi(m) is A000010(m).
 * @author Gregory Morse
 */
public class A143480 extends Sequence1 {

  private final int mIncrement;
  private long mN;
  private Z mPhi = Z.ZERO;

  protected A143480(final int increment) {
    mIncrement = increment;
  }

  /** Construct the sequence. */
  public A143480() {
    this(1);
  }

  @Override
  public Z next() {
    final Z target = mPhi.add(mIncrement);
    final Z phi = Functions.PHI.z(++mN);
    // phi(nk) <= k * phi(n).
    Z m = target.add(phi).subtract(1).divide(phi).max(Z.ONE).multiply(mN);
    while ((mPhi = Functions.PHI.z(m)).compareTo(target) < 0) {
      m = m.add(mN);
    }
    return m;
  }
}
