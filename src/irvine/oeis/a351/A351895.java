package irvine.oeis.a351;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351895 Numbers with an equal number of odd and even digits in their factorial-base representation.
 * @author Gregory Morse
 */
public class A351895 extends FilterSequence {

  /** Construct the sequence. */
  public A351895() {
    super(1, new A000027(), A351895::balanced);
  }

  /**
   * Test whether the factorial-base word has equally many odd and even digits.
   * @param n nonnegative integer
   * @return true if balanced
   */
  public static boolean balanced(final Z n) {
    if (n.bitLength() < Long.SIZE) {
      long rest = n.longValueExact();
      int balance = 0;
      for (long r = 2; rest > 0; ++r) {
        balance += (rest % r & 1) == 0 ? 1 : -1;
        rest /= r;
      }
      return !n.isZero() && balance == 0;
    }
    final List<Z> d = ZUtils.factorialBaseList(n);
    return 2 * d.stream().filter(Z::isOdd).count() == d.size();
  }
}
