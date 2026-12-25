package irvine.oeis.a381;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A381035 Numbers such that the least significant nonzero digit in their primorial base representation (A049345) is 1.
 * @author Gregory Morse
 */
public class A381035 extends FilterSequence {

  /** Construct the sequence. */
  public A381035() {
    super(1, new A000027(), n -> low(n).isOne());
  }

  /**
   * Retrieve the least significant nonzero digit.
   * @param n nonnegative integer
   * @return digit, or zero when absent
   */
  public static Z low(final Z n) {
    final List<Z> d = PrimorialDigits.digits(n);
    for (int k = d.size() - 1; k >= 0; --k) {
      if (!d.get(k).isZero()) {
        return d.get(k);
      }
    }
    return Z.ZERO;
  }
}
