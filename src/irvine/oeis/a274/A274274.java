package irvine.oeis.a274;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A274274 Number of ordered ways to write n as x^3 + y^2 + z^2, where x,y,z are nonnegative integers with y &lt;= z.
 * @author Gregory Morse
 */
public class A274274 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A274274() {
    super(0, 2, k -> k.square(), k -> k.pow(3));
  }
}
