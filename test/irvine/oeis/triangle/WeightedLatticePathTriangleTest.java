package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.triangle.WeightedLatticePathTriangle.Mode;
import irvine.oeis.triangle.WeightedLatticePathTriangle.Statistic;
import junit.framework.TestCase;

public class WeightedLatticePathTriangleTest extends TestCase {

  private void check(final Mode mode, final Statistic marker, final long... expected) {
    final WeightedLatticePathTriangle triangle = new WeightedLatticePathTriangle(mode, marker);
    for (final long value : expected) {
      assertEquals(Z.valueOf(value), triangle.next());
    }
  }

  public void testReturnsFromBothSides() {
    check(Mode.FREE, Statistic.RETURN, 1, 1, 2, 3, 2, 5, 6);
    check(Mode.FREE, Statistic.DOWN_RETURN, 1, 1, 2, 4, 1, 8, 3);
    check(Mode.EXCURSION, Statistic.DOWN_RETURN, 1, 1, 2, 3, 1, 5, 3);
  }

  public void testMeanders() {
    check(Mode.MEANDER, Statistic.HEIGHT, 1, 1, 2, 1, 4, 2, 8, 5, 1);
    check(Mode.MEANDER, Statistic.LENGTH, 1, 0, 1, 0, 2, 1, 0, 0, 5, 1);
  }

  public void testArea() {
    check(Mode.EXCURSION, Statistic.AREA, 1, 1, 2, 3, 1, 5, 2, 1, 8, 5, 3, 1, 13, 10, 8, 4, 2);
    check(Mode.EXCURSION, Statistic.BASE_AREA, 1, 1, 2, 3, 1, 5, 2, 1, 8, 5, 3, 1, 13, 10, 8, 5, 1);
  }

  public void testWeakPeaks() {
    check(Mode.EXCURSION, Statistic.WEAK_PEAK, 1, 1, 2, 3, 1, 5, 2, 1, 8, 5, 3, 1, 13, 11, 8, 4, 1);
  }
}
