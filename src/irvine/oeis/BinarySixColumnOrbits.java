package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Lattice-sum acceleration for six binary columns and row sum three.
 * The complementary row pairs are indexed by the edges of K5.
 * @author Gregory Morse
 */
final class BinarySixColumnOrbits {

  // The number of signed vectors is bounded by (4*n+1)^5 here,
  // since the first five free edge weights determine the other five.
  static final int LIMIT = 64;

  private static final class Action {
    private final int[] mSignedEdges = new int[10];
    private final int[] mPairOrbits;
    private final Z mClassSize;
    private final boolean mIdentity;

    private Action(final int[] partition) {
      mClassSize = Z.valueOf(720).divide(RowMultisetMatrix.centralizer(partition));
      mIdentity = partition.length == 6;
      final int[] permutation = new int[6];
      int start = 0;
      for (final int cycle : partition) {
        final int end = start + cycle;
        for (int j = start; j < end - 1; ++j) {
          permutation[j] = j + 1;
        }
        permutation[end - 1] = start;
        start = end;
      }
      final int[] signed = new int[1 << 6];
      final int[] mask = new int[mSignedEdges.length];
      int edge = 0;
      for (int i = 1; i < 6; ++i) {
        for (int j = i + 1; j < 6; ++j) {
          final int row = 1 | (1 << i) | (1 << j);
          mask[edge] = row;
          signed[row] = edge + 1;
          signed[63 ^ row] = -1 - edge;
          ++edge;
        }
      }
      for (int i = 0; i < mask.length; ++i) {
        int next = 0;
        for (int j = 0; j < permutation.length; ++j) {
          if ((mask[i] & (1 << j)) != 0) {
            next |= 1 << permutation[j];
          }
        }
        mSignedEdges[i] = signed[next];
      }
      final boolean[] seen = new boolean[mask.length];
      final int[] lengths = new int[mask.length];
      int count = 0;
      for (int j = 0; j < seen.length; ++j) {
        if (!seen[j]) {
          int p = j;
          do {
            seen[p] = true;
            ++lengths[count];
            p = Math.abs(mSignedEdges[p]) - 1;
          } while (!seen[p]);
          ++count;
        }
      }
      mPairOrbits = Arrays.copyOf(lengths, count);
    }

    private boolean fixes(final int[] vector) {
      for (int j = 0; j < vector.length; ++j) {
        final int e = mSignedEdges[j];
        if (e > 0 ? vector[e - 1] != vector[j] : vector[-e - 1] != -vector[j]) {
          return false;
        }
      }
      return true;
    }
  }

  private Z[] mValues = {Z.ONE};

  private static Z[] countThrough(final int n) {
    final List<Action> actions = new ArrayList<>();
    final IntegerPartition partitions = new IntegerPartition(6);
    int[] partition;
    while ((partition = partitions.next()) != null) {
      actions.add(new Action(partition));
    }
    final long[][] counts = new long[actions.size()][n + 1];
    final int[] vector = new int[10];
    final int[] roots = new int[4];
    final int limit = 2 * n;
    // Both signs of any fixed vector are fixed; a positive a represents both.
    for (int a = 0; a <= limit; ++a) {
      for (int b = a - limit; b <= limit - a; ++b) {
        final int ab = a + Math.abs(b);
        for (int c = ab - limit; c <= limit - ab; ++c) {
          final int before = ab + Math.abs(c) + Math.abs(a + b + c);
          for (int d = before - limit; d <= limit - before; ++d) {
            final int rest = limit - before - Math.abs(d) - Math.abs(a + b + d);
            if (rest < 0) {
              continue;
            }
            final int s = a + b + c + d;
            // The six edges of K4 sum to zero. The four edges to the
            // fifth vertex are the negative degrees of that K4.
            roots[0] = 0;
            roots[1] = -s;
            roots[2] = -a - d;
            roots[3] = -a - c;
            Arrays.sort(roots);
            final int minimum = roots[3] + roots[2] - roots[1] - roots[0];
            if (rest < minimum) {
              continue;
            }
            final int radius = (rest - minimum) / 2;
            vector[0] = a;
            vector[1] = b;
            vector[2] = c;
            vector[3] = -a - b - c;
            vector[4] = d;
            vector[9] = a + b + d;
            for (int e = roots[1] - radius; e <= roots[2] + radius; ++e) {
              final int cost = Math.abs(e) + Math.abs(e + s) + Math.abs(e + a + d) + Math.abs(e + a + c);
              if (cost <= rest) {
                vector[5] = e;
                vector[6] = -a - d - e;
                vector[7] = -s - e;
                vector[8] = a + c + e;
                final int weight = (limit - rest + cost) / 2;
                for (int j = 0; j < actions.size(); ++j) {
                  final Action action = actions.get(j);
                  if (action.mIdentity || action.fixes(vector)) {
                    counts[j][weight] += a == 0 ? 1 : 2;
                  }
                }
              }
            }
          }
        }
      }
    }
    final Z[] result = new Z[n + 1];
    Arrays.fill(result, Z.ZERO);
    for (int j = 0; j < actions.size(); ++j) {
      final Action action = actions.get(j);
      final Z[] fixed = new Z[n + 1];
      for (int i = 0; i <= n; ++i) {
        fixed[i] = Z.valueOf(counts[j][i]);
      }
      // The common multiplicity of a complementary pair is constant
      // along its pair orbit. A unit adds the orbit length to each sum.
      for (final int length : action.mPairOrbits) {
        for (int i = length; i <= n; ++i) {
          fixed[i] = fixed[i].add(fixed[i - length]);
        }
      }
      for (int i = 0; i <= n; ++i) {
        result[i] = result[i].add(fixed[i].multiply(action.mClassSize));
      }
    }
    for (int i = 0; i <= n; ++i) {
      result[i] = result[i].divide(720);
    }
    return result;
  }

  Z count(final int n) {
    if (n >= mValues.length) {
      mValues = countThrough(Math.max(1, Integer.highestOneBit(n - 1) << 1));
    }
    return mValues[n];
  }
}
