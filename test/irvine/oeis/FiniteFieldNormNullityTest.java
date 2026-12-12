package irvine.oeis;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a358.A358739;
import junit.framework.TestCase;

/**
 * Direct enumeration tests for sums of primary nullities.
 * @author Gregory Morse
 */
public class FiniteFieldNormNullityTest extends TestCase {

  private static int apply(final int n, final int matrix, final int v) {
    int result = 0;
    for (int i = 0; i < n; ++i) {
      if ((v & (1 << i)) != 0) {
        result ^= (matrix >>> (i * n)) & ((1 << n) - 1);
      }
    }
    return result;
  }

  private static int nullity(final int n, final int matrix, final int poly) {
    int count = 0;
    for (int v = 0; v < 1 << n; ++v) {
      int power = v;
      int value = 0;
      for (int p = poly; p != 0; p >>>= 1) {
        if ((p & 1) != 0) {
          value ^= power;
        }
        power = apply(n, matrix, power);
      }
      if (value == 0) {
        ++count;
      }
    }
    return Integer.numberOfTrailingZeros(count);
  }

  public void testPrimaryNullity() {
    final A358739 seq = new A358739();
    for (int n = 1; n <= 3; ++n) {
      final int[] counts = new int[n + 1];
      for (int matrix = 0; matrix < 1 << (n * n); ++matrix) {
        int weight = 0;
        for (int p = 2; p < 2 << n; ++p) {
          if (BinaryPolynomial.isIrreducible(Z.valueOf(p))) {
            weight += nullity(n, matrix, p);
          }
        }
        ++counts[weight];
      }
      for (int k = 1; k <= n; ++k) {
        assertEquals(Z.valueOf(counts[k]), seq.next());
      }
    }
  }
}
