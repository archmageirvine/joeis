package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A215022 NegaFibonacci representation code for n.
 * @author Gregory Morse
 */
public class A215022 extends Sequence0 {

  private long mN = -1;

  /**
   * Return the negaFibonacci representation as decimal digits.
   * @param n signed integer
   * @return representation
   */
  public static Z encode(final Z n) {
    Z remainder = n;
    Z code = Z.ZERO;
    int k = 1;
    while (Functions.FIBONACCI.z(k).compareTo(n.abs()) <= 0) {
      ++k;
    }
    // Below position k the largest positive sum (k odd) is F(k-1),
    // and the most negative sum (k even) is 1 - F(k-1).
    for (; k > 0; --k) {
      code = code.multiply(10);
      final Z bound = Functions.FIBONACCI.z(k - 1);
      final boolean odd = (k & 1) != 0;
      if (odd ? remainder.compareTo(bound) > 0 : remainder.compareTo(bound.negate()) <= 0) {
        final Z term = Functions.FIBONACCI.z(k);
        remainder = odd ? remainder.subtract(term) : remainder.add(term);
        code = code.add(1);
      }
    }
    return code;
  }

  @Override
  public Z next() {
    return encode(Z.valueOf(++mN));
  }
}
