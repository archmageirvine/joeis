package irvine.oeis;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

import junit.framework.TestCase;

/**
 * Independent checks of specialized binomial transforms.
 * @author Gregory Morse
 */
public class BinomialTransformTermsTest extends TestCase {

  private static Z cubic(final long k) {
    return Z.valueOf(k).pow(3).add(1);
  }

  public void testWeighted() {
    for (int w = -5; w <= 5; ++w) {
      final Z[] entries = new Z[31];
      for (int j = 0; j < entries.length; ++j) {
        entries[j] = cubic(j);
      }
      for (int n = 0; n < entries.length; ++n) {
        assertEquals(entries[0], BinomialTransformTerms.weighted(n, w, BinomialTransformTermsTest::cubic));
        for (int j = 0; j < entries.length - n - 1; ++j) {
          entries[j] = entries[j + 1].add(entries[j].multiply(w));
        }
      }
    }
  }

  public void testParity() {
    for (int n = 0; n < 128; ++n) {
      Z xor = Z.ZERO;
      Z sum = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        if (Binomial.binomial(n, k).isOdd()) {
          xor = xor.xor(cubic(k));
          sum = sum.add(cubic(k));
        }
      }
      assertEquals(xor, BinomialTransformTerms.parity(n, Parity.XOR, BinomialTransformTermsTest::cubic));
      assertEquals(sum, BinomialTransformTerms.parity(n, Parity.SUM, BinomialTransformTermsTest::cubic));
      assertEquals(cubic(n), BinomialTransformTerms.parity(n, Parity.INVERSE,
        k -> BinomialTransformTerms.parity(k, Parity.SUM, BinomialTransformTermsTest::cubic)));
    }
  }

  public void testRational() {
    for (int n = 0; n <= 35; ++n) {
      assertEquals(new Q((n & 1) == 0 ? 1 : -1, n + 1), BinomialTransformTerms.rational(n, true, k -> new Q(1, k + 1)));
    }
  }

  public void testCertifiedRounding() {
    final CR step = CR.ONE.shiftRight(130);
    final CR boundary = CR.valueOf(27).add(CR.HALF);
    assertEquals(Z.valueOf(27), BinomialTransformTerms.nearest(boundary.subtract(step)));
    assertEquals(Z.valueOf(28), BinomialTransformTerms.nearest(boundary.add(step)));
    assertEquals(Z.ZERO, BinomialTransformTerms.nearest(CR.ZERO));
  }
}
