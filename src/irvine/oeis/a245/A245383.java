package irvine.oeis.a245;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A245383 Numbers n whose product of decimal digits is a semiprime.
 * @author Gregory Morse
 */
public class A245383 extends DigitMultisetSelector {

  protected A245383(final IntPredicate acceptSum) {
    super(1, true, length -> {
      // One semiprime digit or two prime digits, with ones elsewhere.
      final List<char[]> patterns = new ArrayList<>();
      final char[] digits = new char[length];
      Arrays.fill(digits, '1');
      for (final char c : "469".toCharArray()) {
        digits[length - 1] = c;
        if (acceptSum.test(length - 1 + c - '0')) {
          patterns.add(digits.clone());
        }
      }
      if (length >= 2) {
        final String primes = "2357";
        for (int i = 0; i < primes.length(); ++i) {
          digits[length - 2] = primes.charAt(i);
          for (int j = i; j < primes.length(); ++j) {
            digits[length - 1] = primes.charAt(j);
            if (acceptSum.test(length - 2 + digits[length - 2] - '0' + digits[length - 1] - '0')) {
              patterns.add(digits.clone());
            }
          }
        }
      }
      return patterns;
    });
  }

  /** Construct the sequence. */
  public A245383() {
    this(sum -> true);
  }
}
