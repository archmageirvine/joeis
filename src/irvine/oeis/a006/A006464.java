package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a004.A004200;

/**
 * A006464 Continued fraction for Sum_{n&gt;=0} 1/4^(2^n).
 * @author Sean A. Irvine
 */
public class A006464 extends Sequence0 {

  private final A004200 mSource = new A004200();

  @Override
  public Z next() {
    final Z s = mSource.next();
    return s.add(s.signum());
  }
}
