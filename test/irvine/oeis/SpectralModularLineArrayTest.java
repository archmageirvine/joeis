package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for exact periodic modular character sums.
 * @author Gregory Morse
 */
public class SpectralModularLineArrayTest extends TestCase {

  public void testPeriodicTrace() {
    final int[][] parameters = {{2, 2, 3, 5}, {2, 2, 5, 7}, {2, 2, 3, 9}, {3, 3, 3, 7}};
    for (final int[] p : parameters) {
      for (final boolean rowEqual : new boolean[] {false, true}) {
        for (final boolean colEqual : new boolean[] {false, true}) {
          final ModularLineArray plain = new ModularLineArray(1, 1, 1, p[0], p[1], p[2], 1, rowEqual, p[3], 2, colEqual);
          final SpectralModularLineArray seq = new SpectralModularLineArray(1, 1, 1, p[0], p[1], p[2], 1, rowEqual, p[3], 2, colEqual);
          for (int h = 8; h <= 13; ++h) {
            for (int w = 4; w <= 5; ++w) {
              assertEquals(plain.matrixElement(h, w), seq.matrixElement(h, w));
            }
          }
        }
      }
    }
  }

  public void testTransposeAndNonunitFallback() {
    final ModularLineArray plain = new ModularLineArray(1, 1, 1, 3, 3, 3, 1, true, 5, 1, true);
    final SpectralModularLineArray seq = new SpectralModularLineArray(1, 1, 1, 3, 3, 3, 1, true, 5, 1, true);
    for (int k = 8; k <= 13; ++k) {
      assertEquals(plain.matrixElement(4, k), seq.matrixElement(4, k));
    }
  }

  public void testFrequencyQuotients() {
    for (final int mod : new int[] {5, 7, 9}) {
      for (final boolean rowEqual : new boolean[] {false, true}) {
        final ModularLineArray plain = new ModularLineArray(1, 1, 1, 2, 2, mod, 0, rowEqual, mod, 1, false);
        final SpectralModularLineArray seq = new SpectralModularLineArray(1, 1, 1, 2, 2, mod, 0, rowEqual, mod, 1, false);
        final int maxWidth = mod <= 7 ? 5 : 4;
        for (int h = 8; h <= 12; ++h) {
          for (int w = 4; w <= maxWidth; ++w) {
            assertEquals(plain.matrixElement(h, w), seq.matrixElement(h, w));
          }
        }
      }
    }
  }

  public void testCompositeUnitOrbits() {
    for (final int mod : new int[] {4, 9, 12, 15}) {
      for (int first = 0; first <= 1; ++first) {
        final int start = first;
        final Set<Integer> covered = new HashSet<>();
        final int[] vector = new int[3];
        final SpectralModularLineArray.ModularFrequencyOrbits enumeration = new SpectralModularLineArray.ModularFrequencyOrbits(mod);
        final int[] representatives = {0};
        enumeration.enumerate(vector, start, weight -> {
          ++representatives[0];
          final Set<Integer> orbit = new HashSet<>();
          for (int unit = 1; unit < mod; ++unit) {
            if (Functions.GCD.i(unit, mod) == 1) {
              int value = 0;
              for (final int f : vector) {
                value = mod * value + (unit * f % mod);
              }
              orbit.add(value);
            }
          }
          assertEquals(weight, orbit.size());
          for (final int f : orbit) {
            assertTrue(covered.add(f));
          }
        });
        assertEquals(Z.valueOf(mod).pow(vector.length - start).intValueExact(), covered.size());
        assertEquals((int) enumeration.count(vector.length - start), representatives[0]);
      }
    }
  }

  public void testSimultaneousUnitAndColumnPermutations() {
    // All columns here have the same weight in the row test.
    final ModularLineArray plain = new ModularLineArray(1, 1, 1, 2, 3, 2, 1, true, 5, 2, false);
    final SpectralModularLineArray seq = new SpectralModularLineArray(1, 1, 1, 2, 3, 2, 1, true, 5, 2, false);
    for (int h = 8; h <= 11; ++h) {
      for (int w = 4; w <= 6; ++w) {
        assertEquals(plain.matrixElement(h, w), seq.matrixElement(h, w));
      }
    }
  }
}
