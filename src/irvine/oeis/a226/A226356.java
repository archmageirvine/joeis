package irvine.oeis.a226;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A226356 Number of representations of the n-th factorial group as a (nondecreasing) product of (nontrivial) cyclic groups.
 * @author Gregory Morse
 */
public class A226356 extends Sequence0 {

  private int mN = -1;
  private final List<Z> mElementary = new ArrayList<>();

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ZERO;
    }
    final FactorSequence fs = Jaguar.factor(mN);
    for (final Z p : fs.toZArray()) {
      mElementary.add(p.pow(fs.getExponent(p)));
    }
    Collections.sort(mElementary);
    final HashSet<List<Z>> seen = new HashSet<>();
    final ArrayDeque<List<Z>> queue = new ArrayDeque<>();
    final List<Z> first = List.copyOf(mElementary);
    queue.add(first);
    seen.add(first);
    while (!queue.isEmpty()) {
      final List<Z> factors = queue.removeFirst();
      for (int i = 0; i < factors.size(); ++i) {
        if (i > 0 && factors.get(i).equals(factors.get(i - 1))) {
          continue;
        }
        for (int j = i + 1; j < factors.size(); ++j) {
          if (!factors.get(i).gcd(factors.get(j)).isOne() || j > i + 1 && factors.get(j).equals(factors.get(j - 1))) {
            continue;
          }
          final List<Z> next = new ArrayList<>(factors);
          next.remove(j);
          next.remove(i);
          next.add(factors.get(i).multiply(factors.get(j)));
          Collections.sort(next);
          if (seen.add(next)) {
            queue.add(next);
          }
        }
      }
    }
    return Z.valueOf(seen.size());
  }
}
