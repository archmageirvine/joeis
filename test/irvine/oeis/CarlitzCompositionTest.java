package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;
import junit.framework.TestCase;

/**
 * Tests Carlitz composition recurrences and their counting conventions.
 * @author Gregory Morse
 */
public class CarlitzCompositionTest extends TestCase {

  private static long literal(final int weight, final int length, final int last, final int mask) {
    if (weight == 0) {
      return length == 0 ? 1 : 0;
    }
    if (length == 0) {
      return 0;
    }
    long count = 0;
    for (int p = 1; p <= weight; ++p) {
      if (p != last && (mask & 1 << p) != 0) {
        count += literal(weight - p, length - 1, p, mask);
      }
    }
    return count;
  }

  public void testAllowedParts() {
    final Sequence odd = new CarlitzCompositionSequence(0, Mode.LINEAR, PartSet.ODD);
    final Sequence squares = new CarlitzCompositionSequence(0, Mode.LINEAR, PartSet.SQUARE);
    int oddMask = 0;
    for (int n = 1; n <= 9; n += 2) {
      oddMask |= 1 << n;
    }
    for (int n = 0; n <= 9; ++n) {
      long o = 0;
      long s = 0;
      for (int length = 0; length <= n; ++length) {
        o += literal(n, length, 0, oddMask);
        s += literal(n, length, 0, 1 << 1 | 1 << 4 | 1 << 9);
      }
      assertEquals(Z.valueOf(o), odd.next());
      assertEquals(Z.valueOf(s), squares.next());
    }
  }

  public void testTriangle() {
    final Sequence seq = new CarlitzCompositionTriangle(CarlitzCompositionTriangle.Mode.LINEAR);
    final Sequence other = new CarlitzCompositionTriangle(CarlitzCompositionTriangle.Mode.COMPLEMENT);
    for (int n = 1; n <= 9; ++n) {
      for (int length = 1; length <= n; ++length) {
        final Z term = Z.valueOf(literal(n, length, 0, -1));
        assertEquals(term, seq.next());
        assertEquals(length == 1 ? Z.ONE : irvine.math.z.Binomial.binomial(n - 1, length - 1).subtract(term), other.next());
      }
    }
  }

  public void testSymmetries() {
    final Sequence rootedSymmetric = new CarlitzCompositionSequence(1, Mode.TYPE_II, PartSet.ALL);
    final Sequence symmetric = new CarlitzCompositionSequence(1, Mode.SYMMETRIC, PartSet.ALL);
    final Sequence neck = new CarlitzCompositionSequence(1, Mode.NECKLACE, PartSet.ALL);
    final Sequence dihedral = new CarlitzCompositionSequence(1, Mode.DIHEDRAL, PartSet.ALL);
    for (final long expected : new long[] {1, 1, 2, 2, 3, 6, 7, 11}) {
      final Z reflections = symmetric.next();
      assertEquals(reflections.multiply2().subtract(1), rootedSymmetric.next());
      final Z rotations = neck.next();
      assertEquals(Z.valueOf(expected), rotations);
      assertEquals(rotations.add(reflections).divide2(), dihedral.next());
    }
  }

  public void testParityAndSpan() {
    final Sequence even = new CompositionFirstPartParitySequence(true);
    final Sequence bounded = new CompositionSpanSequence(1, true);
    for (final long expected : new long[] {0, 1, 0, 4, 4, 14}) {
      assertEquals(Z.valueOf(expected), even.next());
    }
    for (final long expected : new long[] {0, 0, 0, 2, 5, 17}) {
      assertEquals(Z.valueOf(expected), bounded.next());
    }
  }
}
