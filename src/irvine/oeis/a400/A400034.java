package irvine.oeis.a400;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A400034 Number of different sets of amounts payable exactly from a purse of coins with positive integer values totaling n.
 * @author Sean A. Irvine
 */
public class A400034 extends Sequence0 {

  private final ArrayList<Set<Z>> mPayableSets = new ArrayList<>();

  @Override
  public Z next() {
    if (mPayableSets.isEmpty()) {
      mPayableSets.add(Collections.singleton(Z.ONE));
      return Z.ONE;
    }
    final int n = mPayableSets.size();
    final Set<Z> next = new HashSet<>();
    for (int k = 1; k <= n; ++k) {
      for (final Z x : mPayableSets.get(n - k)) {
        next.add(x.or(x.shiftLeft(k)));
      }
    }
    mPayableSets.add(next);
    return Z.valueOf(next.size());
  }
}
