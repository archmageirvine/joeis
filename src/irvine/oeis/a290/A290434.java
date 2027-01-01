package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A290434 Semiprimes of the form pq such that p+q+1 is prime.
 * @author Gregory Morse
 */
public class A290434 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return p.add(q).add(1).isProbablePrime();
  }
}
