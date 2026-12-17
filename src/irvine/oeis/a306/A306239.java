package irvine.oeis.a306;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A306239 Number of ways to write n as x^3 + y^3 + pen(z) + pen(w), where x, y, z, w are nonnegative integers with x &lt;= y and z &lt;= w, and pen(k) denotes the pentagonal number k*(3*k-1)/2.
 * @author Gregory Morse
 */
public class A306239 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A306239() {
    super(0, k -> k.pow(3), k -> k.multiply(k.multiply(3).subtract(1)).divide(2));
  }
}
