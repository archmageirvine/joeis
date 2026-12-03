package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a246.A246278;
import irvine.oeis.a246.A246279;
import irvine.oeis.a252.A252752;
import irvine.oeis.a332.A332818;
import irvine.oeis.a341.A341605;
import irvine.oeis.a341.A341606;
import irvine.oeis.a388.A388981;
import irvine.oeis.a388.A388984;
import irvine.oeis.a389.A389088;
import junit.framework.TestCase;

/**
 * Structural checks of the prime-shift arrays.
 * @author Gregory Morse
 */
public class PrimeShiftArrayFamiliesTest extends TestCase {

  public void testAttachmentOffsetAndCoordinateAccess() {
    final A246278 array = new A246278();
    assertEquals(2, array.getOffset());
    assertEquals(Z.TWO, array.next());
    assertEquals(Z.FOUR, array.next());
    assertEquals(Z.THREE, array.next());
    assertEquals(Z.FOUR, array.a(1, 2));
    assertEquals(Z.THREE, array.a(2, 1));
    assertEquals(Z.THREE, new A246279().a(1, 2));
  }

  public void testInverse() {
    final A246278 array = new A246278();
    final A252752 inverse = new A252752();
    assertEquals(Z.ONE, inverse.a(1));
    for (long n = 2; n <= 800; ++n) {
      assertEquals(Z.valueOf(n), inverse.a(array.next()));
    }
  }

  public void testFilteredSeeds() {
    final A388984 seeds = new A388984();
    for (final long expected : new long[] {12, 18, 20, 28}) {
      assertEquals(Z.valueOf(expected), seeds.next());
    }
    final A388981 array = new A388981();
    assertEquals(Z.valueOf(18), array.a(1, 2));
    assertEquals(Z.valueOf(45), array.a(2, 1));
  }

  public void testAlternatingPrimesAndAbundancy() {
    final A332818 shift = new A332818();
    assertEquals(Z.ONE, shift.a(1));
    assertEquals(Z.valueOf(13), shift.a(7));
    assertEquals(Z.valueOf(11), shift.a(13));
    assertEquals(Z.valueOf(17), shift.a(11));
    assertEquals(Z.valueOf(7), new A389088().a(4, 1));
    assertEquals(Z.TWO, new A341605().a(1, 3));
    assertEquals(Z.ONE, new A341606().a(1, 3));
    assertEquals(Z.FOUR, new A341605().a(2, 1));
    assertEquals(Z.THREE, new A341606().a(2, 1));
  }
}
