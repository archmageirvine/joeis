package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A247942 a(n) = n if n &lt;= 3, otherwise the smallest number not occurring earlier having at least one common factor with a(n-2)*a(n-3), but none with a(n-1).
 * @author Gregory Morse
 */
public class A247942 extends MexSequence {

  /** Construct the sequence. */
  public A247942() {
    super(1, (s, n) -> s.mex(k -> !k.gcd(s.a(n - 2).multiply(s.a(n - 3))).equals(Z.ONE) && k.gcd(s.previous()).equals(Z.ONE)), "1, 2, 3");
  }
}
