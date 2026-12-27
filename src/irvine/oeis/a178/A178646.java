package irvine.oeis.a178;

import irvine.math.z.Z;

/**
 * A178646 a(n) = product of divisors d of n such that d^k is not equal to n for any k &gt;= 1.
 * @author Gregory Morse
 */
public class A178646 extends A178645 {

  /** Construct the sequence. */
  public A178646() {
    super(Z.ONE, Z::multiply);
  }
}
