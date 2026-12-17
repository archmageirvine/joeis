package irvine.oeis.a270;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A270969 Number of ways to write n as w^4 + x^2 + y^2 + z^2, where w, x, y and z are nonnegative integers with x &lt;= y &lt;= z.
 * @author Gregory Morse
 */
public class A270969 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A270969() {
    super(0, 3, k -> k.square(), k -> k.pow(4));
  }
}
