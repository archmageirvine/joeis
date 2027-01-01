package irvine.oeis.a117;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A117135 n-digit primes for which the product of the digits is an n-digit number.
 * @author Gregory Morse
 */
public class A117135 extends Sequence1 {

  private final Deque<Z> mPending = new ArrayDeque<>();
  private Z mLimit = Z.ONE;
  private Z mMaxProduct = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      if (mPending.isEmpty()) {
        mMaxProduct = mMaxProduct.multiply(9);
        if (mMaxProduct.compareTo(mLimit) < 0) {
          mMaxProduct = Z.ZERO;
          return null;
        }
        mPending.push(Z.ZERO);
        mLimit = mLimit.multiply(10);
      }
      final Z prefix = mPending.pop();
      final Z shifted = prefix.multiply(10);
      if (shifted.compareTo(mLimit) >= 0) {
        if (prefix.isProbablePrime()) {
          return prefix;
        }
      } else {
        // Even filling the remaining places with nines must give enough digits.
        final int places = Functions.DIGIT_LENGTH.i(mLimit) - 2 - (prefix.isZero() ? 0 : Functions.DIGIT_LENGTH.i(prefix));
        final Z max = Z.NINE.pow(places).multiply(prefix.isZero() ? Z.ONE : Functions.DIGIT_PRODUCT.z(prefix));
        for (int d = 9; d > 0 && max.multiply(10L * d).compareTo(mLimit) >= 0; --d) {
          mPending.push(shifted.add(d));
        }
      }
    }
  }
}
