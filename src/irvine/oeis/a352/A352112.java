package irvine.oeis.a352;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A352112 In the primorial base expansion of n, replace each place value, say A002110(k) with k &gt;= 0, by (-1)^k * A002110(k).
 * @author Gregory Morse
 */
public class A352112 extends LambdaSequence {

  /** Construct the sequence. */
  public A352112() {
    super(0, n -> signed(n, false));
  }

  /**
   * Alternate signs in a primorial expansion, beginning on the right.
   * @param n nonnegative input
   * @param nonzeroOnly toggle sign only at nonzero digits
   * @return signed value
   */
  public static Z signed(final long n, final boolean nonzeroOnly) {
    final List<Z> d = new ArrayList<>(PrimorialDigits.digits(Z.valueOf(n)));
    boolean negate = false;
    for (int k = d.size() - 1; k >= 0; --k) {
      final Z x = d.get(k);
      if (negate) {
        d.set(k, x.negate());
      }
      if (!nonzeroOnly || !x.isZero()) {
        negate = !negate;
      }
    }
    return PrimorialDigits.value(d);
  }
}
