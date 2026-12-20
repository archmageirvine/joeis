package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402973 allocated for Mykola Filipchuk.
 * @author Sean A. Irvine
 */
public class A402973 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    return Functions.FACTORIAL.z(++mN).divide(Functions.FACTORIAL.z(Functions.PRIME_PI.l(mN)));
  }
}
