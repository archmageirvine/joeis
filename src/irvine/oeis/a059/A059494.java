package irvine.oeis.a059;

import irvine.math.z.Z;
import irvine.oeis.a000.A000668;

/**
 * A059494 For odd p such that 2^p-1 is a prime (A000043), write 2^p-1 = x^2+3*y^2; sequence gives values of x.
 * @author Gregory Morse
 */
public class A059494 extends A000668 {

  /** Construct the sequence. */
  public A059494() {
    super.next(); // Skip 3.
  }

  protected Z select(final Z p, final Z x) {
    return x;
  }

  @Override
  public Z next() {
    final Z p = super.next();
    // Cornacchia's algorithm. Every such prime is 3 mod 4.
    Z a = p;
    Z b = p.subtract(3).modPow(p.add(1).divide(4), p);
    while (b.square().compareTo(p) > 0) {
      final Z r = a.mod(b);
      a = b;
      b = r;
    }
    return select(p, b);
  }
}
