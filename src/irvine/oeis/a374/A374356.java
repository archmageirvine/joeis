package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374356 a(n) is the greatest fibbinary number f &lt;= n such that n - f is also  a fibbinary number whose binary expansion has no common 1's with that of f (where fibbinary numbers correspond to A003714).
 * @author Gregory Morse
 */
public class A374356 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A374356() {
    super(0, new A374355(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
