package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence1;

/**
 * A387114 Number of divisors in common to all prime indices of n.
 * @author Gregory Morse
 */
public class A387114 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(++mN);
    return p.length == 0 ? Z.ZERO : Functions.SIGMA0.z(PrimeIndexChoices.gcd(p));
  }
}
