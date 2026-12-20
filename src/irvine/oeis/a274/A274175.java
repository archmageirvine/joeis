package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a002.A002808;

/**
 * A274175 Composite numbers c that set a new record for the number of bases b with 1 &lt; b &lt; c such that c satisfies b^(c-1) == 1 (mod c^2), i.e., such that c is a base-b "Wieferich pseudoprime".
 * @author Georg Fischer
 */
public class A274175 extends A002808 {

  private long mRecord = 0;

  private long count(final Z c) {
    final Z p = Functions.GPF.z(c);
    final Z mod = p.square();
    final Z e = c.subtract(1);
    final Z d = e.gcd(p.subtract(1));
    // Since p does not divide e, the e-th roots of unity modulo p^2 form
    // a group of order d. Raising a primitive root modulo p to p lifts it.
    final Z step = d.isOne() ? Z.ONE : Functions.LEAST_PRIMITIVE_ROOT.z(p).modPow(p.multiply(p.subtract(1).divide(d)), mod);
    final Z square = c.square();
    long count = 0;
    Z r = Z.ONE;
    do {
      for (Z b = r.isOne() ? r.add(mod) : r; b.compareTo(c) < 0; b = b.add(mod)) {
        if (b.modPow(e, square).isOne()) {
          ++count;
        }
      }
      r = r.multiply(step).mod(mod);
    } while (!r.isOne());
    return count;
  }

  @Override
  public Z next() {
    while (true) {
      final Z c = super.next();
      final long cnt = count(c);
      if (cnt > mRecord) {
        mRecord = cnt;
        return c;
      }
    }
  }
}
