package irvine.oeis.a367;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A367070 Numbers k such that k = (product of nonzero digits) * (sum of digits) for the digits of k in base 7.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A367070 extends FiniteSequence {

  /** Construct the sequence. */
  public A367070() {
    super(1, FINITE, new Z[0]);
    // With d digits, 7^(d-1) <= k <= 6^d * 6d, so d <= 49.
    // The nonzero digit product is P = 2^x 3^y 5^z. Exactly y+z digits
    // are 3, 5 or 6, and only the sixes among them contribute a factor of 2.
    final TreeSet<Z> values = new TreeSet<>();
    for (int z = 0; z <= 49; ++z) {
      Z odd = Z.FIVE.pow(z);
      for (int y = 0; y + z <= 49; ++y, odd = odd.multiply(3)) {
        for (int x = 0; x <= y + 2 * (49 - y - z); ++x) {
          final Z product = odd.shiftLeft(x);
          final int length = product.multiply(294).toString(7).length();
          if (y + z + Math.max(0, (x - y + 1) / 2) <= length) {
            // Sum S >= 2x+3y+5z by inspection of each digit, and S*P = S (mod 6).
            final long residue = product.mod(6) - 1;
            for (int s = Math.max(1, 2 * x + 3 * y + 5 * z); s <= 6 * length; ++s) {
              if (s * residue % 6 == 0) {
                final Z k = product.multiply(s);
                if (Functions.DIGIT_SUM.i(7, k) == s && Functions.DIGIT_NZ_PRODUCT.z(7, k).equals(product)) {
                  values.add(k);
                }
              }
            }
          }
        }
      }
    }
    values.forEach(this::add);
  }
}
