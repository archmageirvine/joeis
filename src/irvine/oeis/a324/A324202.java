package irvine.oeis.a324;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexDivisorProfile;
import irvine.oeis.Sequence1;

/**
 * A324202 a(n) = A046523(A332461(n)), where A332461(n) = Product_{d|n, d&gt;1} prime(1+A297167(d)).
 * @author Gregory Morse
 */
public class A324202 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final List<Z> exponents = new ArrayList<>(PrimeIndexDivisorProfile.of(mN).values());
    exponents.sort(Comparator.reverseOrder());
    Z result = Z.ONE;
    for (int k = 0; k < exponents.size(); ++k) {
      result = result.multiply(Functions.PRIME.z(k + 1).pow(exponents.get(k).longValueExact()));
    }
    return result;
  }
}
