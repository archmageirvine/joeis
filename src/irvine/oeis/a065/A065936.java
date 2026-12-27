package irvine.oeis.a065;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a007.A007305;

/**
 * A065936 a(n) is the integer (reduced squarefree) under the square root obtained when the inverse of a variant of Minkowski's question mark function is applied to the n-th ratio A007305(n+1)/A007306(n+1) in the left-hand subtree of Stern-Brocot tree and zero when it results a rational value.
 * @author Gregory Morse
 */
public class A065936 extends A007305 {

  /** Construct the sequence. */
  public A065936() {
    setOffset(1);
    skip(2);
  }

  static Z radicand(final Z num, final Z den) {
    // Drop the finite binary prefix. Each periodic bit contributes a shear;
    // the fixed point has discriminant trace^2 - 4 since the determinant is 1.
    final Z d = den.makeOdd();
    if (d.isOne()) {
      return Z.ZERO;
    }
    final Z start = num.mod(d);
    Z r = start;
    Z a = Z.ONE;
    Z b = Z.ZERO;
    Z c = Z.ZERO;
    Z e = Z.ONE;
    do {
      r = r.multiply2();
      if (r.compareTo(d) < 0) {
        b = b.add(a);
        e = e.add(c);
      } else {
        r = r.subtract(d);
        a = a.add(b);
        c = c.add(e);
      }
    } while (!r.equals(start));
    return Functions.CORE.z(a.add(e).square().subtract(4));
  }

  @Override
  protected Z select(final Z num, final Z den) {
    return radicand(num, den);
  }
}
