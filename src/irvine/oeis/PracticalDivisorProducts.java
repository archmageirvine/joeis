package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;

/**
 * Divisor systems whose subset sums cover a complete interval.
 * @author Gregory Morse
 */
public final class PracticalDivisorProducts {

  private PracticalDivisorProducts() {
  }

  private static boolean covers(final Iterable<Z> values) {
    Z span = Z.ZERO;
    for (final Z d : values) {
      if (d.compareTo(span.add(1)) > 0) {
        return false;
      }
      span = span.add(d);
    }
    return true;
  }

  private static boolean coversProducts(final List<Z> weights) {
    Collections.sort(weights);
    Z span = Z.ONE;
    // The total of the subset products so far is the product of (1+w).
    for (final Z w : weights) {
      if (w.compareTo(span.add(1)) > 0) {
        return false;
      }
      span = span.multiply(w.add(1));
    }
    return true;
  }

  private static List<Z> unitaryWeights(final long n, final boolean totients) {
    final FactorSequence fs = Jaguar.factor(n);
    final List<Z> weights = new ArrayList<>();
    for (final Z p : fs.toZArray()) {
      weights.add(p.pow(fs.getExponent(p)).subtract(totients ? 1 : 0));
    }
    return weights;
  }

  /**
   * Test unitary practical numbers.
   * @param n number to test
   * @return whether the unitary divisor sums cover their full range
   */
  public static boolean isUnitary(final long n) {
    return coversProducts(unitaryWeights(n, false));
  }

  /**
   * Test unitary phi-practical numbers.
   * @param n number to test
   * @return whether the unitary totient sums cover their full range
   */
  public static boolean isUnitaryTotient(final long n) {
    return coversProducts(unitaryWeights(n, true));
  }

  /**
   * Test bi-unitary practical numbers.
   * @param n number to test
   * @return whether the bi-unitary divisor sums cover their full range
   */
  public static boolean isBiunitary(final long n) {
    Z span = Z.ZERO;
    for (final long d : FactorUtils.biunitaryDivisors(n)) {
      if (span.add(1).compareTo(d) < 0) {
        return false;
      }
      span = span.add(d);
    }
    return true;
  }

  /**
   * Test infinitary practical numbers.
   * @param n number to test
   * @return whether the infinitary divisor sums cover their full range
   */
  public static boolean isInfinitary(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final List<Z> weights = new ArrayList<>();
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      for (int b = 1; b <= e; b <<= 1) {
        if ((e & b) != 0) {
          weights.add(p.pow(b));
        }
      }
    }
    return coversProducts(weights);
  }

  /**
   * Test quasi-practical numbers.
   * @param n number to test
   * @return whether the proper divisor sums cover their full range
   */
  public static boolean isQuasi(final long n) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    return covers(java.util.Arrays.asList(d).subList(0, d.length - 1));
  }
}
