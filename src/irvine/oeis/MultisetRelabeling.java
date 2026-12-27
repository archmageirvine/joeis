package irvine.oeis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * Relabel the vertices of a multiset of multisets encoded by nested prime indices.
 * @author Gregory Morse
 */
public class MultisetRelabeling extends Sequence1 {

  /** Normalization or orbit statistic. */
  protected enum Mode { VDD, BRUTE, MINIMUM, COUNT, ACHIRAL, FULL }

  private static final Comparator<int[]> ORDER = (a, b) -> a.length == b.length ? Arrays.compare(a, b) : Integer.compare(a.length, b.length);
  private final Mode mMode;
  private final boolean mFilter;
  private final boolean mNonempty;
  private long mN;

  /**
   * Construct the sequence.
   * @param mode statistic
   * @param filter return matching indices instead of values
   * @param nonempty exclude empty blocks
   */
  protected MultisetRelabeling(final Mode mode, final boolean filter, final boolean nonempty) {
    mMode = mode;
    mFilter = filter;
    mNonempty = nonempty;
  }

  private static Z encode(final int[][] blocks) {
    Z res = Z.ONE;
    for (final int[] block : blocks) {
      Z index = Z.ONE;
      for (final int v : block) {
        index = index.multiply(Functions.PRIME.z(v));
      }
      res = res.multiply(Functions.PRIME.z(index));
    }
    return res;
  }

  private static boolean decreasing(final int[] degree) {
    for (int k = 1; k < degree.length; ++k) {
      if (degree[k] > degree[k - 1]) {
        return false;
      }
    }
    return true;
  }

  private Z statistic(final long n) {
    final int[][] blocks = Arrays.stream(HeinzPartitionSequence.partition(n)).mapToObj(HeinzPartitionSequence::partition).toArray(int[][]::new);
    final int[] vertices = Arrays.stream(blocks).flatMapToInt(Arrays::stream).distinct().sorted().toArray();
    final Permutation perm = new Permutation(vertices.length);
    final Set<String> orbit = new HashSet<>();
    int[][] best = null;
    Z min = Z.valueOf(n);
    int[] p;
    while ((p = perm.next()) != null) {
      final int[] degree = new int[vertices.length];
      final int[][] image = new int[blocks.length][];
      for (int k = 0; k < blocks.length; ++k) {
        image[k] = new int[blocks[k].length];
        for (int j = 0; j < image[k].length; ++j) {
          final int v = p[Arrays.binarySearch(vertices, blocks[k][j])];
          image[k][j] = v + 1;
          ++degree[v];
        }
        Arrays.sort(image[k]);
      }
      Arrays.sort(image, ORDER);
      if (mMode == Mode.MINIMUM) {
        min = min.min(encode(image));
      } else if (mMode == Mode.BRUTE || mMode == Mode.VDD) {
        if ((mMode == Mode.BRUTE || decreasing(degree)) && (best == null || Arrays.compare(image, best, ORDER) < 0)) {
          best = image;
        }
      } else {
        orbit.add(Arrays.deepToString(image));
      }
    }
    switch (mMode) {
      case MINIMUM:
        return min;
      case COUNT:
        return Z.valueOf(orbit.size());
      case ACHIRAL:
        return orbit.size() == 1 ? Z.valueOf(n) : Z.ZERO;
      case FULL:
        return Functions.FACTORIAL.z(vertices.length).equals(Z.valueOf(orbit.size())) ? Z.valueOf(n) : Z.ZERO;
      default:
        return encode(best);
    }
  }

  @Override
  public Z next() {
    while (true) {
      mN = Math.incrementExact(mN);
      // A factor 2 represents an empty block.
      if (!mNonempty || (mN & 1) != 0) {
        final Z value = statistic(mN);
        if (!mFilter || value.equals(Z.valueOf(mN))) {
          return value;
        }
      }
    }
  }
}
