package irvine.oeis.a138;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A138255 Smallest positive integer m such that n divides [2^m/m] (=A000799(m)).
 * @author Gregory Morse
 */
public class A138255 extends Sequence1 {

  private final int mBase;
  private long mN = 0;

  protected A138255(final int base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A138255() {
    this(2);
  }

  @Override
  public Z next() {
    ++mN;
    // n divides floor(b^m/m) precisely when b^m mod (mn) is less than m.
    long m = 1;
    while (LongUtils.modPow(mBase, m, Math.multiplyExact(m, mN)) >= m) {
      ++m;
    }
    return Z.valueOf(m);
  }
}
