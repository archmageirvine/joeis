package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the modular row-difference subgroup transfer.
 * @author Gregory Morse
 */
public class SubgroupModularLineArrayTest extends TestCase {

  private static long literal(final int height, final int[] columns, final int modulus, final int target, final boolean equal) {
    if (height == 0) {
      for (final int c : columns) {
        if ((c == target) != equal) {
          return 0;
        }
      }
      return 1;
    }
    long count = 0;
    for (int row = 0; row < 1 << columns.length; row += modulus) {
      final int[] next = new int[columns.length];
      for (int j = 0; j < next.length; ++j) {
        next[j] = (2 * columns[j] + ((row >>> j) & 1)) % modulus;
      }
      count += literal(height - 1, next, modulus, target, equal);
    }
    return count;
  }

  public void testCompositeSubgroup() {
    final SubgroupModularLineArray.Rule row = new SubgroupModularLineArray.Rule(15, 0, true);
    for (final boolean equal : new boolean[] {false, true}) {
      for (final int target : new int[] {0, 1}) {
        final SubgroupModularLineArray.Rule col = new SubgroupModularLineArray.Rule(15, target, equal);
        final SubgroupModularLineArray.Strip strip = SubgroupModularLineArray.plan(7, 2, 2, row, col).orElseThrow();
        for (int n = 1; n <= 5; ++n) {
          assertEquals(Z.valueOf(literal(n, new int[7], 15, target, equal)), strip.a(n));
        }
      }
    }
  }

  public void testAffineShiftNonunitAndDuplicateRowResidues() {
    final int q = 3;
    final int width = 4;
    final int base = 2;
    final int rowMod = 16;
    final int target = 11;
    final SubgroupModularLineArray.Rule row = new SubgroupModularLineArray.Rule(rowMod, target, true);
    for (final boolean equal : new boolean[] {false, true}) {
      final SubgroupModularLineArray.Rule col = new SubgroupModularLineArray.Rule(2, 1, equal);
      final SubgroupModularLineArray.Strip strip = SubgroupModularLineArray.plan(width, q, base, row, col).orElseThrow();
      final ModularLineArray plain = new ModularLineArray(1, 1, 1, q, base, rowMod, target, true, 2, 1, equal);
      for (int n = 1; n <= 8; ++n) {
        assertEquals(plain.matrixElement(n, width), strip.a(n));
      }
    }
  }

  public void testEmptyRowSet() {
    final SubgroupModularLineArray.Rule row = new SubgroupModularLineArray.Rule(19, 16, true);
    final SubgroupModularLineArray.Rule col = new SubgroupModularLineArray.Rule(3, 0, false);
    final SubgroupModularLineArray.Strip strip = SubgroupModularLineArray.plan(4, 2, 2, row, col).orElseThrow();
    assertEquals(Z.ZERO, strip.a(3));
  }
}
