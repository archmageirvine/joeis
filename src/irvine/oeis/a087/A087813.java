package irvine.oeis.a087;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087813 (1/p)*(binomial(2p,p)-2^p) as p runs through the primes.
 * @author Sean A. Irvine
 */
public class A087813 extends A000040 {

  @Override
  public Z next() {
    final Z p = super.next();
    return Binomial.binomial(p.multiply2(), p).subtract(Z.TWO.pow(p)).divide(p);
  }
}
