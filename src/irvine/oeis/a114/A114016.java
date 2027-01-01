package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A114016 Least n-digit prime which differs from the next prime at every corresponding digit.
 * @author Gregory Morse
 */
public class A114016 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.TWO;
    }
    // A change of leading digit forces the prime gap across one of these boundaries.
    final Z unit = Z.TEN.pow(mN - 1);
    for (int d = 2; d <= 9; ++d) {
      final Z boundary = unit.multiply(d);
      final Z p = Functions.PREV_PRIME.z(boundary);
      final String s = p.toString();
      final String u = Functions.NEXT_PRIME.z(boundary).toString();
      int j = 0;
      while (j < mN && s.charAt(j) != u.charAt(j)) {
        ++j;
      }
      if (j == mN) {
        return p;
      }
    }
    throw new UnsupportedOperationException();
  }
}
