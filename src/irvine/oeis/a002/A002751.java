package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.a000.A000005;

/**
 * A002751 Sum of logarithmic numbers.
 * @author Sean A. Irvine
 */
public class A002751 extends A000005 {

  /** Construct the sequence. */
  public A002751() {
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
