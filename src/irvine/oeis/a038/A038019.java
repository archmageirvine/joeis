package irvine.oeis.a038;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * A038019 Triangle: T(n,k), k&lt;=n: groupoids with no symmetry with n elements and k idempotents.
 * @author Gregory Morse
 */
public class A038019 extends A038018 {

  private final boolean mCommutative;
  private final boolean mSymmetric;

  /**
   * Construct the triangle for a given type of operation.
   * @param commutative require commutativity
   * @param symmetric require a nontrivial automorphism group
   */
  public A038019(final boolean commutative, final boolean symmetric) {
    super(commutative);
    mCommutative = commutative;
    mSymmetric = symmetric;
  }

  /** Construct the sequence. */
  public A038019() {
    this(false, false);
  }

  // Close under multiplication by the old subgroup and one new generator.
  private BitSet extend(final int[][] product, final BitSet group, final int generator) {
    final BitSet closure = (BitSet) group.clone();
    final BitSet pending = new BitSet();
    pending.set(generator);
    while (!pending.isEmpty()) {
      final int i = pending.nextSetBit(0);
      pending.clear(i);
      closure.set(i);
      pending.set(product[i][generator]);
      for (int j = group.nextSetBit(0); j >= 0; j = group.nextSetBit(j + 1)) {
        pending.set(product[i][j]);
        pending.set(product[j][i]);
      }
      pending.andNot(closure);
    }
    return closure;
  }

  // Inclusion-exclusion over prime-order automorphisms, grouped by the subgroup generated.
  private Map<BitSet, Z> weights(final List<int[]> permutations, final int n) {
    final int size = permutations.size();
    final int[][] product = new int[size][size];
    final int[] p = new int[n];
    for (int i = 0; i < size; ++i) {
      for (int j = 0; j < size; ++j) {
        for (int k = 0; k < n; ++k) {
          p[k] = permutations.get(i)[permutations.get(j)[k]];
        }
        product[i][j] = (int) Permutation.pack(p);
      }
    }
    final BitSet identity = new BitSet();
    identity.set(0);
    Map<BitSet, Z> weights = new HashMap<>();
    weights.put(identity, Z.ONE);
    for (int g = 1; g < size; ++g) {
      if (Predicates.PRIME.is(Permutation.order(permutations.get(g)))) {
        final Map<BitSet, Z> next = new HashMap<>(weights);
        for (final Map.Entry<BitSet, Z> e : weights.entrySet()) {
          final BitSet h = e.getKey();
          next.merge(h.get(g) ? h : extend(product, h, g), e.getValue().negate(), Z::add);
        }
        next.values().removeIf(Z::isZero);
        weights = next;
      }
    }
    return weights;
  }

  private void accumulate(final Z[] row, final List<int[]> permutations, final BitSet h, final Z weight) {
    final int n = row.length - 1;
    final BitSet seen = new BitSet();
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = weight;
    int degree = 0;
    for (int x = 0; x < n; ++x) {
      for (int y = mCommutative ? x : 0; y < n; ++y) {
        if (seen.get(n * x + y)) {
          continue;
        }
        // The image of a representative must be fixed by its stabilizer.
        final BitSet allowed = new BitSet();
        allowed.set(0, n);
        final int oldSize = seen.cardinality();
        for (int i = h.nextSetBit(0); i >= 0; i = h.nextSetBit(i + 1)) {
          final int[] p = permutations.get(i);
          final int u = mCommutative ? Math.min(p[x], p[y]) : p[x];
          final int v = mCommutative ? Math.max(p[x], p[y]) : p[y];
          seen.set(n * u + v);
          if (u == x && v == y) {
            for (int k = 0; k < n; ++k) {
              if (p[k] != k) {
                allowed.clear(k);
              }
            }
          }
        }
        // A diagonal orbit contributes either all its points as idempotents or none.
        final int step = x == y ? seen.cardinality() - oldSize : 0;
        degree += step;
        final int choices = allowed.cardinality() - (x == y ? 1 : 0);
        for (int k = degree; k >= 0; --k) {
          counts[k] = counts[k].multiply(choices).add(step > 0 && k >= step ? counts[k - step] : Z.ZERO);
        }
      }
    }
    for (int k = 0; k <= n; ++k) {
      row[k] = row[k].add(counts[k]);
    }
  }

  @Override
  protected Z[] computeRow(final int n) {
    final List<int[]> permutations = new ArrayList<>();
    final Permutation perm = new Permutation(n);
    int[] p;
    while ((p = perm.next()) != null) {
      permutations.add(p.clone());
    }
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    for (final Map.Entry<BitSet, Z> e : weights(permutations, n).entrySet()) {
      accumulate(row, permutations, e.getKey(), e.getValue());
    }
    final Z[] total = mSymmetric ? super.computeRow(n) : null;
    for (int k = 0; k <= n; ++k) {
      final Z rigid = row[k].divide(permutations.size());
      row[k] = mSymmetric ? total[k].subtract(rigid) : rigid;
    }
    return row;
  }
}
