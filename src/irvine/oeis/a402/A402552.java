package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * A402552 a(n) = (Sum_{d|k} omega(d)) / omega(k), where k = A402496(n) and omega = A001221.
 * @author Sean A. Irvine
 */
public class A402552 extends A402496 {

  @Override
  public Z next() {
    final Z k = super.next();
    return Integers.SINGLETON.sumdiv(k, Functions.OMEGA::z).divide(Functions.OMEGA.i(k));
  }
}
