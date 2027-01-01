package irvine.oeis.a023;

import irvine.math.z.Z;
import irvine.oeis.a005.A005117;

/**
 * A023677 Value of x corresponding to the minimal solution of the Pell equation x^2+d*y^2, as d runs through the squarefree numbers.
 * @author Gregory Morse
 */
public class A023677 extends A005117 {

  /** Construct the sequence. */
  public A023677() {
    super.next(); // Skip 1.
  }

  protected Z select(final Z x, final Z y) {
    return x;
  }

  @Override
  public Z next() {
    final Z d = super.next();
    final Z root = d.sqrt();
    // Use the integral basis of the quadratic field: w = (b + sqrt(d)) / h.
    final Z h = d.mod(4) == 1 ? Z.TWO : Z.ONE;
    final Z b = h.subtract(1);
    Z u = b;
    Z v = h;
    Z p0 = Z.ZERO;
    Z p = Z.ONE;
    Z q0 = Z.ONE;
    Z q = Z.ZERO;
    do {
      final Z a = root.add(u).divide(v);
      final Z pp = p.multiply(a).add(p0);
      final Z qq = q.multiply(a).add(q0);
      p0 = p;
      p = pp;
      q0 = q;
      q = qq;
      u = a.multiply(v).subtract(u);
      v = d.subtract(u.square()).divide(v);
    } while (!v.equals(h));
    // p - q*w has norm +/-1. Clear the common denominator if necessary.
    final Z x = h.multiply(p).subtract(b.multiply(q));
    return q.isEven() && x.isEven() ? select(x.divide2(), q.divide2()) : select(x, q);
  }
}
