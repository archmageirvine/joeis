package irvine.oeis.a266;

/**
 * A266405 Start with a(1) = 1, then always choose for a(n) the least unused number such that A002487(a(n)*a(n-1)) = A002487(a(n)) * A002487(a(n-1)), where A002487 is Stern-Brocot sequence.
 * @author Gregory Morse
 */
public class A266405 extends A266351 {

  @Override
  protected long image(final long n) {
    // Track the consecutive Stern values at each binary prefix.
    long a = 1;
    long b = 1;
    for (long bit = Long.highestOneBit(n) >>> 1; bit != 0; bit >>>= 1) {
      if ((n & bit) == 0) {
        b += a;
      } else {
        a += b;
      }
    }
    return a;
  }
}
