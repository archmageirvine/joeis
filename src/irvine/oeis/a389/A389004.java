package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A389004 Smallest k such that the sum of digits of k^2 in base 10 is divisible by n.
 * @author Gregory Morse
 */
public class A389004 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    // A square and its digit sum agree modulo 9. Skip impossible multiples.
    long min = mN;
    while (min % 9 != 0 && min % 9 != 1 && min % 9 != 4 && min % 9 != 7) {
      min += mN;
    }
    long k = 1;
    while (true) {
      final long square = Math.multiplyExact(k, k);
      final long sum = Functions.DIGIT_SUM.l(square);
      if (sum % mN == 0) {
        return Z.valueOf(k);
      }
      // Skip a block if even filling its suffix with nines falls short.
      long prefix = square;
      long best = sum;
      long scale = 1;
      while (best + 9 - prefix % 10 < min) {
        best += 9 - prefix % 10;
        prefix /= 10;
        scale = Math.multiplyExact(scale, 10);
      }
      if (scale > 1) {
        final long end = Math.multiplyExact(prefix + 1, scale);
        k = (long) Math.sqrt(end);
        if (Math.multiplyExact(k, k) < end) {
          ++k;
        }
      } else {
        ++k;
      }
    }
  }
}
