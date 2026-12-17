package irvine.oeis.a271;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A271099 Number of ordered ways to write n as u^3 + v^3 + 2*x^3 + 2*y^3 + 3*z^3, where u, v, x, y and z are nonnegative integers with u &lt;= v and x &lt;= y.
 * @author Gregory Morse
 */
public class A271099 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A271099() {
    super(0, k -> k.pow(3), k -> k.pow(3).multiply(2), k -> k.pow(3).multiply(3));
  }
}
