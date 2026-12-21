package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374355 a(n) is the least fibbinary number f &lt;= n such that n - f is also a fibbinary number whose binary expansion has no common 1's with that of f (where fibbinary numbers correspond to A003714).
 * @author Gregory Morse
 */
public class A374355 extends LambdaSequence {

  /** Construct the sequence. */
  public A374355() {
    super(0, n -> A374354.term(Z.valueOf(n), Z.ZERO));
  }
}
