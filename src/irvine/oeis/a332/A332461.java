package irvine.oeis.a332;

import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexDivisorProfile;
import irvine.oeis.Sequence1;

/**
 * A332461 a(n) = Product_{d|n, d&gt;1} A000040(A297113(d)), where A000040(n) gives the n-th prime, and A297113(n) = the excess of n plus the index of the largest dividing prime (A046660 + A061395).
 * @author Gregory Morse
 */
public class A332461 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z result = Z.ONE;
    for (final Map.Entry<Z, Z> e : PrimeIndexDivisorProfile.of(mN).entrySet()) {
      result = result.multiply(Functions.PRIME.z(e.getKey()).pow(e.getValue().longValueExact()));
    }
    return result;
  }
}
