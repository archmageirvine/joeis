package irvine.oeis.a340;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A340256 Lexicographically earliest sequence of distinct nonnegative terms such that for any n &gt;= 0, a(n+1) is obtained by altering the leftmost digit (which is not a leading zero) in the primorial base representation of a(n) or if this is not possible by altering the rightmost leading zero in the primorial base representation of a(n).
 * @author Gregory Morse
 */
public class A340256 extends Sequence0 {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mLast = Z.ZERO;

  @Override
  public Z next() {
    if (mSeen.isEmpty()) {
      mSeen.add(mLast);
      return mLast;
    }
    final List<Z> digits = PrimorialDigits.digits(mLast);
    // Try existing positions from the left before extending the word.
    for (int i = 0; ; ++i) {
      final int k = i < digits.size() ? digits.size() - i - 1 : i;
      final Z place = Functions.PRIMORIAL_COUNT.z(k);
      final Z start = mLast.subtract(place.multiply(PrimorialDigits.digit(digits, k)));
      final Z limit = start.add(place.multiply(Functions.PRIME.z(k + 1)));
      for (Z x = start; x.compareTo(limit) < 0; x = x.add(place)) {
        if (mSeen.add(x)) {
          mLast = x;
          return x;
        }
      }
    }
  }
}
