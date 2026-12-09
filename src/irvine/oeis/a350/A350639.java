package irvine.oeis.a350;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.MonotoneLatticeGrowth;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A350639 a(n) is the number of connected components in the set of cells added at stage n of the cellular automaton described in A350632.
 * described in A350632.
 * @author Gregory Morse
 */
public class A350639 extends Sequence0 {

  private static final Lattice LATTICE = Lattices.Z2Q;
  private final MonotoneLatticeGrowth mGrowth = new MonotoneLatticeGrowth(LATTICE, 1, 2, LATTICE.origin());
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    if (mN > 1) {
      mGrowth.advance();
    }
    final Set<Long> remaining = new HashSet<>();
    for (final long p : mGrowth.frontier()) {
      remaining.add(p);
    }
    final Deque<Long> queue = new ArrayDeque<>();
    int count = 0;
    // Components use edge or corner contact, just as the birth rule does.
    while (!remaining.isEmpty()) {
      ++count;
      final long root = remaining.iterator().next();
      remaining.remove(root);
      queue.add(root);
      while (!queue.isEmpty()) {
        for (final long p : LATTICE.neighbours(queue.removeFirst())) {
          if (remaining.remove(p)) {
            queue.addLast(p);
          }
        }
      }
    }
    return Z.valueOf(count);
  }
}
