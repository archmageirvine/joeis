package irvine.oeis.a259;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A259850 Numbers k such that k/phi(k) equals sigma(x)/x  for some x&lt;=k.
 * @author Gregory Morse
 */
public class A259850 extends Sequence1 {

  private final HashSet<Q> mAbundancies = new HashSet<>();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final Z n = Z.valueOf(++mN);
      mAbundancies.add(new Q(Functions.SIGMA1.z(n), n));
      if (mAbundancies.contains(new Q(n, Functions.PHI.z(n)))) {
        return n;
      }
    }
  }
}
