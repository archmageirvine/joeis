package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003714;

/**
 * A379213 a(n) is the number of nonnegative integers m such that A184615(m) = A003714(n).
 * @author Gregory Morse
 */
public class A379213 extends Sequence0 {

  private final A003714 mFibbinary = new A003714();

  @Override
  public Z next() {
    final Z positive = mFibbinary.next();
    // Count choices of mutually nonadjacent negative digits away from the positive digits.
    Z prev = Z.ONE;
    Z total = Z.ONE;
    for (int k = 0; k < positive.bitLength() - 1; ++k) {
      final Z old = total;
      if (!positive.testBit(k) && !positive.testBit(k + 1) && (k == 0 || !positive.testBit(k - 1))) {
        total = total.add(prev);
      }
      prev = old;
    }
    return total;
  }
}
