package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * Reduce pairs of parts by addition or multiplication.
 * @author Gregory Morse
 */
public class PartitionReductions extends HeinzWords {

  /** Statistic of the reachable partitions. */
  protected enum Result {
    /** Number of reachable partitions, including the initial partition. */
    ALL,
    /** Number of reachable singleton partitions. */
    SINGLETONS,
    /** Largest reachable singleton. */
    MAXIMUM
  }

  /**
   * Construct the sequence.
   * @param result statistic to return
   * @param multiplyOnes allow multiplication of a pair containing 1
   */
  protected PartitionReductions(final Result result, final boolean multiplyOnes) {
    super(p -> count(p, result, multiplyOnes));
  }

  private static void visit(final List<Z> parts, final boolean multiplyOnes, final Set<List<Z>> seen) {
    if (!seen.add(parts)) {
      return;
    }
    for (int i = 0; i < parts.size(); ++i) {
      if (i > 0 && parts.get(i).equals(parts.get(i - 1))) {
        continue;
      }
      for (int j = i + 1; j < parts.size(); ++j) {
        if (j > i + 1 && parts.get(j).equals(parts.get(j - 1))) {
          continue;
        }
        final Z a = parts.get(i);
        final Z b = parts.get(j);
        final List<Z> remaining = new ArrayList<>(parts);
        remaining.remove(j);
        remaining.remove(i);
        final List<Z> sum = new ArrayList<>(remaining);
        sum.add(a.add(b));
        Collections.sort(sum);
        visit(sum, multiplyOnes, seen);
        if (multiplyOnes || !a.equals(Z.ONE)) {
          remaining.add(a.multiply(b));
          Collections.sort(remaining);
          visit(remaining, multiplyOnes, seen);
        }
      }
    }
  }

  private static Z count(final int[] p, final Result result, final boolean multiplyOnes) {
    final Set<List<Z>> seen = new HashSet<>();
    visit(Arrays.stream(p).sorted().mapToObj(Z::valueOf).collect(Collectors.toList()), multiplyOnes, seen);
    switch (result) {
      case ALL:
        return Z.valueOf(seen.size());
      case SINGLETONS:
        return Z.valueOf(p.length == 0 && !multiplyOnes ? 1 : seen.stream().filter(s -> s.size() == 1).count());
      default:
        return seen.stream().filter(s -> s.size() == 1).map(s -> s.get(0)).max(Z::compareTo).orElse(Z.ZERO);
    }
  }
}
