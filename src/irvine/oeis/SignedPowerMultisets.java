package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Multisets of signed powers of two summing to zero.
 * The letter zero contributes +1; the other letters contribute
 * plus or minus two raised to their absolute value.
 * @author Gregory Morse
 */
public class SignedPowerMultisets extends UpperLeftTriangle {

  /** Construct the array by antidiagonals. */
  public SignedPowerMultisets() {
    super(1);
    hasRAM(true);
  }

  private static void include(final Z[][] counts, final int step) {
    for (int j = 1; j < counts.length; ++j) {
      final int center = counts.length - 1;
      for (int c = center - j + 1; c < center + j; ++c) {
        final Z value = counts[j - 1][c];
        if (value != null) {
          final int pos = c + step;
          counts[j][pos] = counts[j][pos] == null ? value : counts[j][pos].add(value);
        }
      }
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Z[][] counts = new Z[n + 1][2 * n + 1];
    // Before the twos, the number of copies of +1 must be even.
    for (int j = 0; j <= n; j += 2) {
      counts[j][n + j / 2] = Z.ONE;
    }
    for (int exponent = 1; exponent <= n + k - 2; ++exponent) {
      include(counts, 1);
      include(counts, -1);
      // Odd balances cannot be canceled by the larger powers. Divide
      // the others by two to express them in units of the next power.
      for (int j = 0; j <= n; ++j) {
        final Z[] row = new Z[2 * n + 1];
        for (int c = -j / 2; c <= j / 2; ++c) {
          row[n + c] = counts[j][n + 2 * c];
        }
        counts[j] = row;
      }
    }
    return counts[n][n] == null ? Z.ZERO : counts[n][n];
  }
}
