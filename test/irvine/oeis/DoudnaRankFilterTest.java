package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.a135.A135141;
import irvine.oeis.a163.A163511;
import irvine.oeis.a227.A227413;
import irvine.oeis.a252.A252463;
import irvine.oeis.a252.A252737;
import irvine.oeis.a278.A278222;
import irvine.oeis.a292.A292943;
import irvine.oeis.a292.A292944;
import irvine.oeis.a347.A347381;
import irvine.oeis.a364.A364294;
import irvine.oeis.a364.A364296;
import irvine.oeis.a364.A364563;
import irvine.oeis.a364.A364956;
import irvine.oeis.a364.A364961;
import irvine.oeis.a374.A374219;
import junit.framework.TestCase;

/**
 * Literal checks for the Doudna block enumerators and related recurrences.
 * @author Gregory Morse
 */
public class DoudnaRankFilterTest extends TestCase {

  private static boolean ancestor(final A252463 parent, final Z label, Z descendant) {
    while (descendant.compareTo(label) > 0) {
      descendant = parent.a(descendant);
    }
    return descendant.equals(label);
  }

  public void testRankBlocks() {
    final A005940 doudna = new A005940();
    final A163511 mirrored = new A163511();
    final A252463 parent = new A252463();
    final Sequence mirrorDifference = new A364294();
    final Sequence difference = new A364563();
    final Sequence mirrorDescendant = new A364956();
    final Sequence oddDescendant = new A364961();
    mirrored.next();
    for (long n = 1; n <= 2048; ++n) {
      final Z key = Z.valueOf(n);
      final Z direct = doudna.next();
      final Z other = mirrored.next();
      if ((n & 1) != 0) {
        if (key.compareTo(direct) >= 0) {
          assertEquals(key.subtract(direct), difference.next());
        }
        if (key.compareTo(other) >= 0) {
          assertEquals(key.subtract(other), mirrorDifference.next());
        }
        if (ancestor(parent, key, direct)) {
          assertEquals(key, oddDescendant.next());
        }
      }
      if (ancestor(parent, key, other)) {
        assertEquals(key, mirrorDescendant.next());
      }
    }
  }

  public void testMirroredMasksAndDistanceBuckets() {
    final A292943 ordinary = new A292943();
    final A292944 mirrored = new A292944();
    final Sequence masks = new A364296();
    final A347381 distance = new A347381();
    final Sequence matches = new A374219();
    for (int n = 1; n <= 1024; ++n) {
      if ((n & 1) != 0 && ordinary.a(n).equals(mirrored.a(n))) {
        assertEquals(Z.valueOf(n), masks.next());
      }
      final Z[] divisors = Jaguar.factor(n).divisors();
      if (divisors.length > 2) {
        boolean equal = true;
        final Z expected = distance.a(n);
        for (final Z d : divisors) {
          equal &= d.isOne() || distance.a(d).equals(expected);
        }
        if (equal) {
          assertEquals(Z.valueOf(n), matches.next());
        }
      }
    }
  }

  public void testLevelSumsAndPrimeCompositeInverse() {
    final Sequence sums = new A252737();
    final A005940 doudna = new A005940();
    final A135141 rank = new A135141();
    final A227413 label = new A227413();
    final A278222 signature = new A278222();
    assertEquals(doudna.next(), sums.next());
    for (int depth = 1; depth <= 10; ++depth) {
      Z total = Z.ZERO;
      for (int k = 0; k < (1 << (depth - 1)); ++k) {
        total = total.add(doudna.next());
      }
      assertEquals(total, sums.next());
    }
    for (int n = 1; n <= 1024; ++n) {
      assertEquals(Z.valueOf(n), rank.a(label.a(n)));
      assertEquals(Z.valueOf(n), label.a(rank.a(n)));
      assertEquals(FactorUtils.leastPrimeSignature(doudna.a(n)), signature.a(n - 1));
    }
  }
}
