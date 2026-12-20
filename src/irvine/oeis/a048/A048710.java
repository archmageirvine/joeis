package irvine.oeis.a048;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A048710 Family 1 "Rule 90 x Rule 150 Array" read by antidiagonals.
 * @author Georg Fischer
 */
public class A048710 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A048710() {
    super(0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // (1+x+x^2)^n (1+x^2)^k over GF(2); squaring doubles the exponents.
    Z term = Z.ONE;
    for (int i = n; i != 0; i &= i - 1) {
      final int shift = Integer.lowestOneBit(i);
      term = term.xor(term.shiftLeft(shift)).xor(term.shiftLeft(2 * shift));
    }
    for (int i = k; i != 0; i &= i - 1) {
      term = term.xor(term.shiftLeft(2 * Integer.lowestOneBit(i)));
    }
    return term;
  }
}
