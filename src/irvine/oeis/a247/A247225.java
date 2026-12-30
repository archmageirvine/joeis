package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A247225 a(n) = n if n &lt;= 3, a(4)=5, otherwise the smallest number not occurring earlier having at least one common factor with a(n-3), but none with a(n-1)*a(n-2).
 * @author Gregory Morse
 */
public class A247225 extends MexSequence {

  /** Construct the sequence. */
  public A247225() {
    super(1, (s, n) -> s.mex(k -> !k.gcd(s.a(n - 3)).equals(Z.ONE) && k.gcd(s.a(n - 2).multiply(s.previous())).equals(Z.ONE)), "1, 2, 3, 5");
  }
}
