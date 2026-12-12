package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a115.A115873;

/**
 * A391587
 * @author Gregory Morse
 */
public class A391587 extends Sequence1 {

  private final A115873 mA = new A115873();
  private long mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(++mN).multiply2().subtract(mA.next());
  }
}
