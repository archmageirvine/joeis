package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.a000.A000203;

/**
 * A002750 Sum of logarithmic numbers.
 * @author Sean A. Irvine
 */
public class A002750 extends A000203 {

  /** Construct the sequence. */
  public A002750() {
    super(0);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    return A002748.coefficient(n, super::a, false);
  }

  @Override
  public Z next() {
    return a(mN++);
  }
}
