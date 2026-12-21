package irvine.oeis.a213;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006577;

/**
 * A213198 Number of iterations of  the map n -&gt; f(f(f(...f(n)...))) to reach the end of the cycle, where f(n) = A006577(n), the initial number n is not counted.
 * @author Gregory Morse
 */
public class A213198 extends Sequence1 {

  private final A006577 mSteps = new A006577();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final Set<Z> seen = new HashSet<>();
    Z x = mN;
    while (seen.add(x)) {
      if (Z.ONE.equals(x)) {
        return Z.valueOf(seen.size() - 1);
      }
      final Z y = mSteps.a(x);
      if (y.equals(x)) {
        return Z.valueOf(seen.size() - 1);
      }
      x = y;
    }
    return Z.valueOf(seen.size());
  }
}
