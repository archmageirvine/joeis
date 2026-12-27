package irvine.oeis.a196;

import irvine.math.z.Z;

/**
 * A196441 a(n) = the product of number k &lt;= n such that GCQ_A(n, k) = LCQ_A(n, k) = 0 (see definition in comments).
 * @author Gregory Morse
 */
public class A196441 extends A196437 {

  /** Construct the sequence. */
  public A196441() {
    super(Z::multiply);
  }
}
