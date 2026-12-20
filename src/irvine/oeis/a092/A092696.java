package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.a062.A062209;

/**
 * A092696 Smoothly undulating palindromic primes of the form (12*10^n-21)/99.
 * @author Georg Fischer
 */
public class A092696 extends A062209 {

  @Override
  public Z next() {
    return Z.TEN.pow(super.next()).multiply(4).subtract(7).divide(33);
  }
}
