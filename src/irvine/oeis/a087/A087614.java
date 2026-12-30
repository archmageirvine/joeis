package irvine.oeis.a087;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087614 Number of unlabeled acyclic preferences/voting outcomes, indifference and undecidedness/incompleteness permitted (Social Choice Theory).
 * @author Gregory Morse
 */
public class A087614 extends Sequence1 {

  private final Map<int[], Z> mCache = new TreeMap<>(Arrays::compare);
  private int mN = 0;

  // Inclusion-exclusion over nonempty unions of permutation cycles
  // consisting of sources of the strict preference digraph.
  private Z sources(final int[] a, final int[] s, final int k, final int cycles, final Z ways) {
    if (k < a.length) {
      Z sum = Z.ZERO;
      for (int j = 0; j <= a[k]; ++j) {
        s[k] = j;
        sum = sum.add(sources(a, s, k + 1, cycles + j, ways.multiply(Binomial.binomial(a[k], j))));
      }
      return sum;
    }
    if (cycles == 0) {
      return Z.ZERO;
    }
    int inside = 0;
    int across = 0;
    final int[] rest = new int[a.length];
    for (int i = 1; i < a.length; ++i) {
      rest[i] = a[i] - s[i];
      inside += s[i] * (i / 2) + i * s[i] * (s[i] - 1) / 2;
      for (int j = 1; j < a.length; ++j) {
        final int g = Functions.GCD.i(i, j);
        if (j < i) {
          inside += g * s[i] * s[j];
        }
        across += g * s[i] * (a[j] - s[j]);
      }
    }
    // Each pair orbit within the sources permits a tie or no decision;
    // across the cut an outgoing strict preference is also possible.
    final Z t = ways.shiftLeft(inside).multiply(Z.THREE.pow(across)).multiply(fixed(rest));
    return (cycles & 1) == 0 ? t.negate() : t;
  }

  private Z fixed(final int[] a) {
    final Z old = mCache.get(a);
    if (old != null) {
      return old;
    }
    final Z res = sources(a, new int[a.length], 1, 0, Z.ONE);
    mCache.put(a, res);
    return res;
  }

  @Override
  public Z next() {
    final IntegerPartition ip = new IntegerPartition(++mN);
    mCache.clear();
    mCache.put(new int[mN + 1], Z.ONE);
    Q sum = Q.ZERO;
    int[] p;
    while ((p = ip.next()) != null) {
      final int[] a = new int[mN + 1];
      IntegerPartition.toCountForm(p, a);
      sum = sum.add(new Q(fixed(a), PartitionUtils.per(a)));
    }
    return sum.toZ();
  }
}
