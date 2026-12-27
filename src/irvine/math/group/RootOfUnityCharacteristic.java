package irvine.math.group;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts of matrices over finite fields with characteristic polynomial x^n - 1.
 * @author Gregory Morse
 */
public final class RootOfUnityCharacteristic {

  private RootOfUnityCharacteristic() { }

  /**
   * Count matrices over the given field with characteristic polynomial x^n - 1.
   * @param n positive matrix dimension
   * @param q field size
   * @param characteristic characteristic of the field
   * @return the number of matrices
   */
  public static Z count(final int n, final int q, final int characteristic) {
    if (n <= 0 || characteristic < 2 || q < characteristic) {
      throw new IllegalArgumentException();
    }
    int m = n;
    while (m % characteristic == 0) {
      m /= characteristic;
    }
    final int multiplicity = n / m;
    Z numerator = Z.valueOf(q).pow((long) n * (n + (long) multiplicity - 2) / 2);
    Z qi = Z.ONE;
    for (int i = 1; i <= n; ++i) {
      qi = qi.multiply(q);
      numerator = numerator.multiply(qi.subtract(1));
    }
    Z denominator = Z.ONE;
    final int[] exact = new int[m + 1];
    long residue = 1;
    int remaining = m;
    for (int d = 1; remaining > 0; ++d) {
      // The roots of x^m - 1 in GF(q^d) are those with degrees dividing d.
      residue = residue * q % m;
      final int total = Functions.GCD.i(m, residue - 1);
      final int number = total - exact[d];
      if (number > 0) {
        remaining -= number;
        for (int j = d; j <= m - d; j += d) {
          exact[j + d] += number;
        }
        final Z step = Z.valueOf(q).pow(d);
        Z power = Z.ONE;
        // Every irreducible factor of degree d occurs with the same multiplicity.
        // This is Reiner's prescribed-characteristic-polynomial count.
        for (int i = 1; i <= multiplicity; ++i) {
          power = power.multiply(step);
          denominator = denominator.multiply(power.subtract(1).pow(number / d));
        }
      }
    }
    return numerator.divide(denominator);
  }
}
