package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001220;

/**
 * A178812 (2^(p-1) - 1)/p^2 modulo prime p, if p^2 divides 2^(p-1) - 1.
 * @author Georg Fischer
 */
public class A178812 extends Sequence1 {

  private final A001220 mPrimes = new A001220();

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    return Z.TWO.modPow(p.subtract(1), p.pow(3)).subtract(1).divide(p.square());
  }
}
