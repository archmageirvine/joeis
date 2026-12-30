package irvine.oeis.a008;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A008337 Number of orbits on points that are at n steps from 0 in E_8 lattice.
 * @author Gregory Morse
 */
public class A008337 extends Sequence0 {

  // Dynkin labels: a chain of seven vertices with a branch at vertex 2.
  private static final int[][] NEIGHBOURS = {{1}, {0, 2}, {1, 3, 7}, {2, 4}, {3, 5}, {4, 6}, {5}, {2}};
  private final List<int[]> mRoots = new ArrayList<>();
  private final Set<int[]> mSeen = new TreeSet<>(Arrays::compare);
  private List<int[]> mShell = new ArrayList<>();

  private static void reflect(final int[] v, final int i) {
    for (final int j : NEIGHBOURS[i]) {
      v[j] += v[i];
    }
    v[i] = -v[i];
  }

  /** Construct the sequence. */
  public A008337() {
    // Generate the roots as the orbit of the first simple root.
    final Set<int[]> roots = new TreeSet<>(Arrays::compare);
    final int[] first = new int[8];
    first[0] = 2;
    first[1] = -1;
    roots.add(first);
    mRoots.add(first);
    for (int k = 0; k < mRoots.size(); ++k) {
      for (int i = 0; i < 8; ++i) {
        final int[] root = mRoots.get(k).clone();
        reflect(root, i);
        if (roots.add(root)) {
          mRoots.add(root);
        }
      }
    }
  }

  private static int[] dominant(final int[] point, final int[] root) {
    final int[] v = new int[8];
    for (int i = 0; i < v.length; ++i) {
      v[i] = point[i] + root[i];
    }
    int k = 0;
    while (k < v.length) {
      if (v[k] < 0) {
        reflect(v, k);
        k = 0;
      } else {
        ++k;
      }
    }
    return v;
  }

  @Override
  public Z next() {
    if (mSeen.isEmpty()) {
      final int[] origin = new int[8];
      mShell.add(origin);
      mSeen.add(origin);
      return Z.ONE;
    }
    final List<int[]> shell = new ArrayList<>();
    for (final int[] point : mShell) {
      for (final int[] root : mRoots) {
        final int[] v = dominant(point, root);
        if (mSeen.add(v)) {
          shell.add(v);
        }
      }
    }
    mShell = shell;
    return Z.valueOf(shell.size());
  }
}
