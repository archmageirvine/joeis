package irvine.oeis.a330;

import irvine.math.z.Z;

/**
 * A330078 a(n) = denominator of Sum_{1 &lt;= i &lt; j &lt;= d(n)} 1/(d_j - d_i), sum over ordered pairs of divisors of n, where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A330078 extends A330077 {

  @Override
  public Z next() {
    return sum().den();
  }
}
