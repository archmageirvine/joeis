package irvine.oeis.a162;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A162251 Sum of digits of product of previous terms, with a(1) = 2.
 * @author Gregory Morse
 */
public class A162251 extends Sequence1 {

  // Keep the product in decimal blocks so that summing digits requires no base conversion.
  private static final int BASE = 10000000;
  private int[] mProduct = {2};
  private int mLength = 0;

  @Override
  public Z next() {
    if (mLength == 0) {
      mLength = 1;
      return Z.TWO;
    }
    long sum = 0;
    for (int k = 0; k < mLength; ++k) {
      sum += Functions.DIGIT_SUM.l(mProduct[k]);
    }
    long carry = 0;
    for (int k = 0; k < mLength; ++k) {
      carry += sum * mProduct[k];
      mProduct[k] = (int) (carry % BASE);
      carry /= BASE;
    }
    while (carry > 0) {
      if (mLength == mProduct.length) {
        mProduct = Arrays.copyOf(mProduct, 2 * mLength);
      }
      mProduct[mLength++] = (int) (carry % BASE);
      carry /= BASE;
    }
    return Z.valueOf(sum);
  }
}
