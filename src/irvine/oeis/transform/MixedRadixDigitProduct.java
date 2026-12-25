package irvine.oeis.transform;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntUnaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Find the least positive integer with a given digit product in a mixed radix.
 * @author Gregory Morse
 */
public final class MixedRadixDigitProduct {
  private MixedRadixDigitProduct() { }

  /**
   * Find the minimum integer whose digits have the specified product.
   * @param n positive digit product
   * @param radix radix of each position, beginning with position zero at the right
   * @return the minimum integer
   */
  public static Z least(final long n, final IntUnaryOperator radix) {
    if (n <= 1) {
      return Z.valueOf(n);
    }
    final Z[] divisors = Jaguar.factor(n).divisorsSorted();
    Map<Long, Z> products = Map.of(1L, Z.ZERO);
    Z place = Z.ONE;
    for (int k = 0; ; ++k) {
      final int r = radix.applyAsInt(k);
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> state : products.entrySet()) {
        final long remaining = n / state.getKey();
        for (final Z d : divisors) {
          final long digit = d.longValueExact();
          if (digit >= r) {
            break;
          }
          if (remaining % digit == 0) {
            next.merge(state.getKey() * digit, state.getValue().add(place.multiply(digit)), Z::min);
          }
        }
      }
      if (next.containsKey(n)) {
        // All longer words are greater than any word at this width.
        return next.get(n);
      }
      products = next;
      place = place.multiply(r);
    }
  }
}
