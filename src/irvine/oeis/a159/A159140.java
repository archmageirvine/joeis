package irvine.oeis.a159;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A159140 Number of permutations of 1..n containing the relative rank sequence { 213564 } at any spacing.
 * @author Gregory Morse
 */
public class A159140 extends AbstractSequence {

  // Backelin, West and Xin: replacing the initial 21 with 12 preserves the avoidance count.
  // Count 123564-avoiders by the protected-tail recurrence of arXiv:2609.15642, (25)-(27).
  private final Map<List<Integer>, Z> mEmpty = new HashMap<>(Map.of(List.of(0, 0, 0), Z.ONE));
  private final Map<List<Integer>, Map<List<Integer>, Z>> mKernel = new HashMap<>();
  private int mN = 5;

  /** Construct the sequence. */
  public A159140() {
    super(6);
  }

  private static List<Integer> move(final List<Integer> p, final int band, final int h) {
    final List<Integer> q = new ArrayList<>(p);
    q.set(band, h);
    if (band + 1 < p.size()) {
      q.set(band + 1, p.get(band + 1) + p.get(band) - h - 1);
    }
    return q;
  }

  private static void add(final Map<List<Integer>, Z> sum, final Map<List<Integer>, Z> row, final Z weight) {
    for (final Map.Entry<List<Integer>, Z> entry : row.entrySet()) {
      final Z value = weight.equals(Z.ONE) ? entry.getValue() : entry.getValue().multiply(weight);
      sum.merge(entry.getKey(), value, Z::add);
    }
  }

  private Map<List<Integer>, Z> kernel(final List<Integer> p, final int block) {
    if (block == 0) {
      return Map.of(p, Z.ONE);
    }
    final List<Integer> key = new ArrayList<>(p);
    key.add(block);
    final Map<List<Integer>, Z> known = mKernel.get(key);
    if (known != null) {
      return known;
    }
    final Map<List<Integer>, Z> sum = new HashMap<>();
    final int last = p.size() - 1;
    for (int i = 0; i <= last; ++i) {
      for (int h = 0; h < p.get(i); ++h) {
        add(sum, kernel(move(p, i, h), block + (i == last ? p.get(i) - h - 1 : 0)), Z.ONE);
      }
    }
    for (int left = 0; left < block; ++left) {
      for (final Map.Entry<List<Integer>, Z> first : kernel(p, left).entrySet()) {
        add(sum, kernel(first.getKey(), block - 1 - left), first.getValue());
      }
    }
    mKernel.put(key, sum);
    return sum;
  }

  private Z empty(final List<Integer> p) {
    final Z known = mEmpty.get(p);
    if (known != null) {
      return known;
    }
    Z total = Z.ZERO;
    final int last = p.size() - 1;
    for (int i = 0; i <= last; ++i) {
      for (int h = 0; h < p.get(i); ++h) {
        final List<Integer> q = move(p, i, h);
        if (i < last) {
          total = total.add(empty(q));
        } else {
          final Map<List<Integer>, Z> row = kernel(q, p.get(i) - h - 1);
          for (final Map.Entry<List<Integer>, Z> entry : row.entrySet()) {
            total = total.add(empty(entry.getKey()).multiply(entry.getValue()));
          }
        }
      }
    }
    mEmpty.put(p, total);
    return total;
  }

  @Override
  public Z next() {
    return Functions.FACTORIAL.z(++mN).subtract(empty(List.of(mN, 0, 0)));
  }
}
