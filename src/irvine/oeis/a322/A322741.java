package irvine.oeis.a322;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A322741 Sorted list of 84 distinct triangle areas corresponding to the unique solution to the problem of placing 9 points on a grid rectangle of minimal area, such that all triangles formed by any 3 of the points have distinct areas &gt; 0.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A322741 extends FiniteSequence {

  protected A322741(final int[][] points) {
    super(1, FINITE, new int[0]);
    // Double areas by determinants, using the point configuration in the OEIS.
    final TreeSet<Integer> areas = new TreeSet<>();
    for (int i = 0; i < points.length; ++i) {
      final int x = points[i][0];
      final int y = points[i][1];
      for (int j = 0; j < i; ++j) {
        for (int k = 0; k < j; ++k) {
          areas.add(Math.abs((points[j][0] - x) * (points[k][1] - y) - (points[k][0] - x) * (points[j][1] - y)));
        }
      }
    }
    for (final int n : areas) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A322741() {
    this(new int[][] {{0, 3}, {1, 9}, {2, 0}, {3, 10}, {4, 11}, {12, 2}, {17, 11}, {18, 1}, {18, 4}});
  }
}
