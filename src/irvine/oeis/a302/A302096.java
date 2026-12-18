package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a050.A050278;

/**
 * A302096 a(n) is the smallest pandigital number divisible by n, or 0 if no such pandigital number exists.
 * @author Georg Fischer
 */
public class A302096 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN % 100 != 0 && mN <= 9876543210L) {
      final A050278 pandigital = new A050278();
      Z t;
      while ((t = pandigital.next()) != null) {
        if (t.mod(mN) == 0) {
          return t;
        }
      }
    }
    return Z.ZERO;
  }
}
