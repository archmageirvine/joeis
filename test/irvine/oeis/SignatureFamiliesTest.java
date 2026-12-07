package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.a023.A023117;
import irvine.oeis.cons.TranscendentalSignatureSequence;
import irvine.oeis.triangle.BeattyRankArray;
import irvine.util.Pair;
import junit.framework.TestCase;

/**
 * Tests for polynomial signatures and antidiagonal ranks.
 * @author Gregory Morse
 */
public class SignatureFamiliesTest extends TestCase {

  public void testRanks() {
    final BeattyRankArray a = new BeattyRankArray(CR.SQRT2, false);
    final Sequence signature = new A023117(CR.SQRT2) { };
    final int[] rows = new int[150];
    for (int n = 0; n < 24; ++n) {
      for (int k = 0; k <= n; ++k) {
        final Z rank = a.next();
        if (rank.compareTo(Z.valueOf(rows.length)) < 0) {
          rows[rank.intValueExact()] = k + 1;
        }
      }
    }
    for (int n = 1; n <= 80; ++n) {
      assertTrue(rows[n] != 0);
      assertEquals(Z.valueOf(rows[n]), signature.next());
    }
  }

  public void testPolynomialSignature() {
    final CR square = CR.PI.multiply(CR.PI);
    final List<Pair<CR, Integer>> brute = new ArrayList<>();
    for (int a = 0; a < 32; ++a) {
      for (int b = 0; b < 10; ++b) {
        for (int c = 0; c < 4; ++c) {
          brute.add(new Pair<>(CR.valueOf(a).add(CR.PI.multiply(b)).add(square.multiply(c)), a + 1));
        }
      }
    }
    brute.sort((a, b) -> a == b ? 0 : a.left().compareTo(b.left()));
    assertTrue(brute.get(63).left().compareTo(CR.PI.pow(3)) < 0);
    final Sequence seq = new TranscendentalSignatureSequence(CR.PI);
    for (int k = 0; k < 64; ++k) {
      assertEquals(Z.valueOf(brute.get(k).right()), seq.next());
    }
  }
}
