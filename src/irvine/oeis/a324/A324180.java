package irvine.oeis.a324;

import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexDivisorProfile;
import irvine.oeis.Sequence1;

/**
 * A324180 SumXOR variant of A297168.
 * @author Gregory Morse
 */
public class A324180 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.isOne()) {
      return Z.ZERO;
    }
    final Map<Z, Z> profile = PrimeIndexDivisorProfile.of(mN);
    // The statistic at n itself is the greatest key.
    Z greatest = Z.ZERO;
    for (final Z key : profile.keySet()) {
      greatest = greatest.max(key);
    }
    profile.computeIfPresent(greatest, (k, v) -> v.subtract(1));
    Z xor = Z.ZERO;
    for (final Map.Entry<Z, Z> e : profile.entrySet()) {
      if (e.getValue().isOdd()) {
        xor = xor.setBit(e.getKey().intValueExact() - 1);
      }
    }
    return xor;
  }
}
