package irvine.oeis.a273;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A273915 Number of ordered ways to write n as w^5 + x^2 + y^2 + z^2, where w,x,y,z are nonnegative integers with x &lt;= y &lt;= z.
 * @author Gregory Morse
 */
public class A273915 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A273915() {
    super(0, 3, k -> k.square(), k -> k.pow(5));
  }
}
