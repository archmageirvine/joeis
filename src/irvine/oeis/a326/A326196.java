package irvine.oeis.a326;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326196 Number of divisors of n that are reachable from n with some combination of transitions x -&gt; gcd(x,sigma(x)) and x -&gt; gcd(x,phi(x)).
 * @author Gregory Morse
 */
public class A326196 extends Sequence1 {

  private long mN;

  private void visit(final long n, final Set<Long> seen) {
    if (seen.add(n) && n > 1) {
      visit(Functions.GCD.l(n, Functions.SIGMA1.l(n)), seen);
      visit(Functions.GCD.l(n, Functions.PHI.l(n)), seen);
    }
  }

  @Override
  public Z next() {
    final Set<Long> seen = new HashSet<>();
    visit(++mN, seen);
    return Z.valueOf(seen.size());
  }
}
