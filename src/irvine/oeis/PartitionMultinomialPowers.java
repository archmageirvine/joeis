package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Power sums of multinomial coefficients indexed by integer partitions.
 * @author Gregory Morse
 */
public final class PartitionMultinomialPowers {

  private final Map<Integer, Z[]> mColumns = new HashMap<>();

  private Z[] powers(final int limit, final int power) {
    final Z[] values = new Z[limit + 1];
    Arrays.fill(values, Z.ZERO);
    values[0] = Z.ONE;
    for (int part = 1; part <= limit; ++part) {
      for (int n = part; n <= limit; ++n) {
        // The partitions containing this part are obtained by appending
        // it once to a partition with the same upper bound.
        values[n] = values[n].add(Binomial.binomial(n, part).pow(power).multiply(values[n - part]));
      }
    }
    return values;
  }

  /**
   * Sum over partitions of a fixed size, at a fixed power.
   * @param n partition size
   * @param power exponent on the multinomial coefficients
   * @return the sum
   */
  public Z value(final int n, final int power) {
    if (n == 0) {
      return Z.ONE;
    }
    if (power == 0) {
      return Functions.PARTITIONS.z(n);
    }
    Z[] column = mColumns.get(power);
    if (column == null || n >= column.length) {
      column = powers(column == null ? n : Math.max(n, 2 * column.length), power);
      mColumns.put(power, column);
    }
    return column[n];
  }
}
