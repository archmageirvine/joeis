package irvine.oeis.a348;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A348890 Number of ways to write n as 5*w^4 + x^4 + y^2 + z^2, where w,x,y,z are nonnegative integers with y &lt;= z.
 * @author Gregory Morse
 */
public class A348890 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A348890() {
    super(0, 2, k -> k.square(), k -> k.pow(4).multiply(5), k -> k.pow(4));
  }
}
