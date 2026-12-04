package irvine.oeis.a267;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a002.A002144;
import irvine.oeis.a002.A002145;

/**
 * A267101 2 followed by permutation of odd primes, where each n-th prime of the form 4k+1 (A002144) has been replaced with the n-th prime of the form 4k+3 (A002145) and vice versa.
 * @author Gregory Morse
 */
public class A267101 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final A002144 mOne = new A002144();
  private final A002145 mThree = new A002145();
  private final Map<Z, Z> mPartners = new HashMap<>();

  /**
   * Match a prime with the prime of the same rank in the opposite residue class.
   * @param p prime; 2 is left fixed
   * @return the partner of p
   */
  public Z partner(final Z p) {
    if (Z.TWO.equals(p)) {
      return p;
    }
    Z q;
    while ((q = mPartners.get(p)) == null) {
      final Z one = mOne.next();
      final Z three = mThree.next();
      mPartners.put(one, three);
      mPartners.put(three, one);
    }
    return q;
  }

  @Override
  public Z next() {
    return partner(mPrimes.next());
  }
}
