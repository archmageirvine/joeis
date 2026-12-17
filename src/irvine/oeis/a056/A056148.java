package irvine.oeis.a056;

import irvine.math.z.Z;
import irvine.oeis.a055.A055934;

/**
 * A056148 a(0) = 1, a(n) = number of a(k), for 0 &lt;= k &lt;= n-1, that divide n.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A056148 extends A055934 {

  /** Construct the sequence. */
  public A056148() {
    super((n, k) -> n.mod(k).isZero() ? Z.ONE : Z.ZERO);
  }
}
