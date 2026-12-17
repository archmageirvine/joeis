package irvine.oeis.a055;

import irvine.math.z.Z;

/**
 * A055935 a(0)=1; a(n) = Sum_{j&lt;n, gcd(n,a(j)) = 1} a(j).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A055935 extends A055934 {

  /** Construct the sequence. */
  public A055935() {
    super((n, k) -> Z.ONE.equals(n.gcd(k)) ? k : Z.ZERO);
  }
}
