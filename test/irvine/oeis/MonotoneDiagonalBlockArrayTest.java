package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import junit.framework.TestCase;

/**
 * Tests the binary diagonal-score transfer.
 * @author Gregory Morse
 */
public class MonotoneDiagonalBlockArrayTest extends TestCase {

  public void testA253756() {
    final MonotoneDiagonalBlockArray array = new MonotoneDiagonalBlockArray(Statistic.MEDIAN, Statistic.MEDIAN, true, false);
    assertEquals(Z.valueOf(512), array.matrixElement(3, 3));
    assertEquals(Z.valueOf(23096), array.matrixElement(4, 4));
    assertEquals(array.matrixElement(3, 5), array.matrixElement(5, 3));
  }

  public void testA254390() {
    final MonotoneDiagonalBlockArray array = new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MAXIMUM, false, true);
    for (final long expected : new long[] {512, 3372, 3372, 21304, 35529, 21304}) {
      assertEquals(Z.valueOf(expected), array.next());
    }
    assertEquals(Z.valueOf(406548), array.matrixElement(4, 5));
    assertEquals(Z.valueOf(409051), array.matrixElement(5, 4));
  }

  public void testUnconstrained() {
    final MonotoneDiagonalBlockArray array = new MonotoneDiagonalBlockArray(Statistic.SUM, Statistic.MINIMUM, true, true);
    assertEquals(Z.ONE.shiftLeft(18), array.matrixElement(2, 9));
    assertEquals(Z.ONE.shiftLeft(9), array.matrixElement(3, 3));
  }
}
