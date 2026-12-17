package irvine.oeis.a273;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A273429 Number of ordered ways to write n as x^6 + y^2 + z^2 + w^2, where x,y,z,w are nonnegative integers with y &lt;= z &lt;= w.
 * @author Gregory Morse
 */
public class A273429 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A273429() {
    super(0, 3, k -> k.square(), k -> k.pow(6));
  }
}
