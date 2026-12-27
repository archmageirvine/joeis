package irvine.oeis.a007;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A007716 Number of polynomial symmetric functions of matrix of order n under separate row and column permutations.
 * @author Sean A. Irvine
 */
public class A007716 extends Sequence0 {

  private final Map<List<Integer>, Z> mCache = new HashMap<>();
  private int mN = -1;

  // A cycle of blocks of length d uses whole cycles of the permutation,
  // each of length divisible by d. Fix the phase of the first cycle;
  // each further cycle in this block orbit has d choices of phase.
  private Z orbit(final List<Integer> cycles, final int pos, final int d, final List<Integer> rest) {
    if (pos == cycles.size()) {
      return cached(rest);
    }
    final int len = cycles.get(pos);
    int end = pos;
    while (end < cycles.size() && cycles.get(end) == len) {
      ++end;
      rest.add(len);
    }
    final int count = end - pos;
    Z sum = orbit(cycles, end, d, rest);
    Z ways = Z.ONE;
    for (int j = 1; j <= count; ++j) {
      rest.remove(rest.size() - 1);
      if (len % d == 0) {
        ways = ways.multiply(count - j + 1).multiply(d).divide(j);
        sum = sum.add(ways.multiply(orbit(cycles, end, d, rest)));
      }
    }
    return sum;
  }

  private Z cached(final List<Integer> cycles) {
    if (cycles.isEmpty() || cycles.get(0) == 1) {
      return Functions.BELL.z(cycles.size());
    }
    Z value = mCache.get(cycles);
    if (value == null) {
      value = fixed(cycles);
      mCache.put(new ArrayList<>(cycles), value);
    }
    return value;
  }

  private Z fixed(final List<Integer> cycles) {
    final int first = cycles.get(0);
    if (first == 1) {
      return Functions.BELL.z(cycles.size());
    }
    // A cycle in a fixed block can be contracted to one fixed point.
    // This defers grouping all fixed blocks to a single Bell number.
    final List<Integer> contracted = new ArrayList<>(cycles.subList(1, cycles.size()));
    contracted.add(1);
    Z sum = cached(contracted);
    for (int d = 2; d <= first; ++d) {
      if (first % d == 0) {
        sum = sum.add(orbit(cycles, 1, d, new ArrayList<>()));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // A degree-n monomial is a pair of set partitions of its n factors:
    // equal row indices and equal column indices. Apply Burnside to the
    // simultaneous action on the factors, not to the two index sets.
    final IntegerPartition partitions = new IntegerPartition(mN);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      final List<Integer> cycles = new ArrayList<>(p.length);
      for (final int i : p) {
        cycles.add(i);
      }
      sum = sum.add(fixed(cycles).square().multiply(IntegerPartition.permCount(p)));
    }
    return sum.divide(Functions.FACTORIAL.z(mN));
  }
}
