package irvine.oeis.a087;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087729 Let X be the poset of finite subsets of the positive integers. The sequence is the number of downsets in X of cardinality n modulo equivalence by permutations of the positive integers.
 * @author Sean A. Irvine
 */
public class A087729 extends Sequence0 {

  // Only good for a few terms

  private static class State {
    final Set<Long> mFaces;
    final int mVertices;

    State(final Set<Long> faces, final int vertices) {
      mFaces = faces;
      mVertices = vertices;
    }
  }

  private Map<String, State> mStates = null;

  private static String key(final long[] faces, final int v) {
    return v + ":" + Arrays.toString(faces);
  }

  private void addCanonical(final Set<Long> faces, final int v) {
    final long[] source = new long[faces.size()];
    int k = 0;
    for (final long f : faces) {
      source[k++] = f;
    }
    final long[] best = new long[source.length];
    canonicalize(source, v, 0, new int[v], new boolean[v], best, new boolean[] {false});
    mStates.putIfAbsent(key(best, v), new State(toSet(best), v));
  }

  private static Set<Long> toSet(final long[] a) {
    final Set<Long> s = new HashSet<>();
    for (final long x : a) {
      s.add(x);
    }
    return s;
  }

  private static void canonicalize(final long[] faces, final int v,
                                   final int depth, final int[] perm,
                                   final boolean[] used, final long[] best,
                                   final boolean[] initialized) {
    if (depth == v) {
      final long[] transformed = new long[faces.length];
      for (int i = 0; i < faces.length; ++i) {
        final long x = faces[i];
        long y = 0;
        for (int j = 0; j < v; ++j) {
          if ((x & (1L << j)) != 0) {
            y |= 1L << perm[j];
          }
        }
        transformed[i] = y;
      }
      Arrays.sort(transformed);
      if (!initialized[0] || LongUtils.lt(transformed, best)) {
        System.arraycopy(transformed, 0, best, 0, best.length);
        initialized[0] = true;
      }
      return;
    }
    for (int j = 0; j < v; ++j) {
      if (!used[j]) {
        used[j] = true;
        perm[depth] = j;
        canonicalize(faces, v, depth + 1, perm, used, best, initialized);
        used[j] = false;
      }
    }
  }

  @Override
  public Z next() {
    if (mStates == null) {
      mStates = new HashMap<>();
      return Z.ONE;
    }
    if (mStates.isEmpty()) {
      final Set<Long> initial = new HashSet<>();
      initial.add(0L);
      addCanonical(initial, 0);
      return Z.ONE;
    }
    final Map<String, State> previous = mStates;
    mStates = new HashMap<>();
    for (final State state : previous.values()) {
      final int v = state.mVertices;
      // introduce a new vertex
      final Set<Long> enlarged = new HashSet<>(state.mFaces);
      enlarged.add(1L << v);
      addCanonical(enlarged, v + 1);
      // add a face on existing vertices
      final long limit = 1L << v;
      for (long mask = 1; mask < limit; ++mask) {
        if (state.mFaces.contains(mask)) {
          continue;
        }
        boolean admissible = true;
        for (int bit = 0; bit < v; ++bit) {
          if ((mask & (1L << bit)) != 0
            && !state.mFaces.contains(mask ^ (1L << bit))) {
            admissible = false;
            break;
          }
        }
        if (admissible) {
          final Set<Long> faces = new HashSet<>(state.mFaces);
          faces.add(mask);
          addCanonical(faces, v);
        }
      }
    }
    return Z.valueOf(mStates.size());
  }
}
