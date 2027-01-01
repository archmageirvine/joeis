package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A245663 The first number k such that the sum of the base n digits of k! does not divide k!.
 * @author Gregory Morse
 */
public class A245663 extends Sequence2 {

  private int mN = 1;

  @Override
  public Z next() {
    ++mN;
    // Maintain k! in base mN to avoid repeated radix conversions.
    int[] digits = {1};
    int len = 1;
    Z f = Z.ONE;
    for (int k = 2; ; ++k) {
      f = f.multiply(k);
      long carry = 0;
      long sum = 0;
      for (int i = 0; i < len || carry != 0; ++i) {
        if (i == digits.length) {
          digits = java.util.Arrays.copyOf(digits, 2 * i);
        }
        carry += (long) k * digits[i];
        digits[i] = (int) (carry % mN);
        sum += digits[i];
        carry /= mN;
        len = Math.max(len, i + 1);
      }
      if (sum > k && f.mod(sum) != 0) {
        return Z.valueOf(k);
      }
    }
  }
}
