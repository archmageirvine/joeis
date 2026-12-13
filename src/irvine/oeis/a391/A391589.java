package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a115.A115873;

/**
 * A391589 a(n) = A003817(n) - A115873(n), where A115873(n) = the least k &gt;= 1 for which A048720(A065621(n),k) = n*k.
 * @author Gregory Morse
 */
public class A391589 extends Sequence1 {

  private final A115873 mA = new A115873();
  private long mN = 0;

  @Override
  public Z next() {
    return A391588.ones(++mN).subtract(mA.next());
  }
}
