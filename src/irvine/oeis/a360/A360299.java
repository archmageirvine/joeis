package irvine.oeis.a360;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A360299 a(n) is the number of terms in the n-th row of A360298.
 * @author Gregory Morse
 */
public class A360299 extends Sequence1 {

  private Map<Z, Z> mCounts = Map.of(Z.ONE, Z.ONE);
  private int mN;

  protected Z value(final Map<Z, Z> counts) {
    return counts.values().stream().reduce(Z.ZERO, Z::add);
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      final Map<Z, Z> next = new HashMap<>();
      mCounts.forEach((m, count) -> A360298.children(m, mN, v -> next.merge(v, count, Z::add)));
      mCounts = next;
    }
    return value(mCounts);
  }
}
