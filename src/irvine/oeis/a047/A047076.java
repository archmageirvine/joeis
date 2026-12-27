package irvine.oeis.a047;

import java.math.BigInteger;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A047076 a(n+1) is the smallest palindromic prime containing exactly 2 more digits on each end than the previous term, with a(n) as a central substring.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A047076 extends FiniteSequence {

  private static Z extend(final Z n, final int limit) {
    for (int k = limit / 10; k < limit; ++k) {
      final String s = String.valueOf(k);
      final BigInteger p = new BigInteger(s + n + new StringBuilder(s).reverse());
      if (p.isProbablePrime(80)) {
        return Z.valueOf(p);
      }
    }
    return null;
  }

  protected A047076(final int width) {
    super(1, FINITE, new Z[0]);
    final int limit = Z.TEN.pow(width).intValueExact();
    for (Z n = Z.TWO; n != null; n = extend(n, limit)) {
      add(n);
    }
  }

  /** Construct the sequence. */
  public A047076() {
    this(2);
  }
}
