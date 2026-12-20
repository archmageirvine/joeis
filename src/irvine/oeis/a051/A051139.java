package irvine.oeis.a051;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000994;
import irvine.oeis.a000.A000995;

/**
 * A051139 a(n) = A000994(n+2) - A000995(n+2).
 * @author Sean A. Irvine
 */
public class A051139 extends Sequence0 {

  private final Sequence mA = new A000994().skip(2);
  private final Sequence mB = new A000995().skip(2);

  @Override
  public Z next() {
    return mA.next().subtract(mB.next());
  }
}
