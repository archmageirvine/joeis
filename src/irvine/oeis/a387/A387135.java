package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence1;

/**
 * A387135 Number of distinct prime factors in common to all prime indices of n.
 * @author Gregory Morse
 */
public class A387135 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(++mN);
    return p.length == 0 ? Z.ZERO : Functions.OMEGA.z(PrimeIndexChoices.gcd(p));
  }
}
