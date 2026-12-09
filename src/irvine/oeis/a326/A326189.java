package irvine.oeis.a326;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a302.A302042;

/**
 * A326189 Number of distinct nonnegative integers that are reachable from n with some nonempty combination of transitions x -&gt; A032742(x) and x -&gt; A302042(x).
 * @author Gregory Morse
 */
public class A326189 extends Sequence1 {

  private final A302042 mDiscard = new A302042();
  private long mN = 0;

  @Override
  public Z next() {
    final Z start = Z.valueOf(++mN);
    final Deque<Z> work = new ArrayDeque<>();
    final Set<Z> visited = new HashSet<>();
    work.add(start);
    visited.add(start);
    while (!work.isEmpty()) {
      final Z n = work.removeFirst();
      if (!n.isOne()) {
        final Z ordinary = n.divide(Functions.LPF.z(n));
        final Z sieve = mDiscard.a(n);
        if (visited.add(ordinary)) {
          work.add(ordinary);
        }
        if (visited.add(sieve)) {
          work.add(sieve);
        }
      }
    }
    return Z.valueOf(visited.size() - 1);
  }
}
