package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a270.A270418;
import irvine.oeis.a270.A270419;

/**
 * A273672 Permutation of natural numbers induced by looking up the position of fraction A270418(n)/A270419(n) from the full Stern-Brocot tree A007305(n+1)/A047679(n-1).
 * @author Gregory Morse
 */
public class A273672 extends Sequence1 {

  private final A270418 mNum = new A270418();
  private final A270419 mDen = new A270419();

  /**
   * Position of a positive fraction in the full Stern-Brocot tree.
   * @param num numerator
   * @param den denominator
   * @return one-based position
   */
  public static Z position(final Z num, final Z den) {
    Z a = num;
    Z b = den;
    Z index = Z.ONE;
    while (!a.equals(b)) {
      if (a.compareTo(b) < 0) {
        final int k = b.subtract(1).divide(a).intValueExact();
        b = b.subtract(a.multiply(k));
        index = index.shiftLeft(k);
      } else {
        final int k = a.subtract(1).divide(b).intValueExact();
        a = a.subtract(b.multiply(k));
        index = index.add(1).shiftLeft(k).subtract(1);
      }
    }
    return index;
  }

  @Override
  public Z next() {
    return position(mNum.next(), mDen.next());
  }
}
