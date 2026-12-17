package irvine.oeis.a056;

import irvine.math.z.Z;
import irvine.oeis.a055.A055934;

/**
 * A056149 a(0) = 1, a(m) = number of a(k), 0 &lt;= k &lt;= m-1, where gcd(m, a(k)) = 1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A056149 extends A055934 {

  /** Construct the sequence. */
  public A056149() {
    super((n, k) -> Z.ONE.equals(n.gcd(k)) ? Z.ONE : Z.ZERO);
  }
}
