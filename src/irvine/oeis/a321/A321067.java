package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.a096.A096033;

/**
 * A321067 Considering Pythagorean triple (a,b,c) with a &lt; b &lt; c, least a such that there exists a primitive triple where c - b is the n-th term of A096033.
 * @author Gregory Morse
 */
public class A321067 extends A096033 {

  @Override
  public Z next() {
    // Write c-b = f*s^2 with f = 1 or 2. Then a = f*s*t and
    // a < b is equivalent to t > (1 + sqrt(2))*s.
    final Z d = super.next();
    final boolean even = d.isEven();
    final Z s = (even ? d.divide2() : d).sqrt();
    Z t = s.add(s.square().multiply2().sqrt()).add(1);
    while (!s.gcd(t).equals(Z.ONE) || (even ? s.isEven() == t.isEven() : t.isEven())) {
      t = t.add(1);
    }
    return s.multiply(t).multiply(even ? 2 : 1);
  }
}
