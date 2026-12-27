package irvine.oeis.a196;

import irvine.math.z.Z;

/**
 * A196439 a(n) = the sum of numbers k &lt;= n such that GCQ_A(n, k) = LCQ_A(n, k) = 0 (see definition in comments).
 * @author Gregory Morse
 */
public class A196439 extends A196437 {

  /** Construct the sequence. */
  public A196439() {
    super(Z::add);
  }
}
