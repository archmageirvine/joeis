package irvine.oeis.a317;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A317713 Number of distinct terminal subtrees of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A317713 extends Sequence1 {

  private Z mN = Z.ZERO;

  private void visit(final Z n, final Set<Z> seen) {
    if (seen.add(n) && !n.isOne()) {
      for (final Z p : Jaguar.factor(n).toZArray()) {
        visit(Functions.PRIME_PI.z(p), seen);
      }
    }
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Set<Z> seen = new HashSet<>();
    visit(mN, seen);
    return Z.valueOf(seen.size());
  }
}
