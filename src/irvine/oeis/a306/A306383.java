package irvine.oeis.a306;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A306383 Number of ways to write n as x*(2x+1) + y*(2y+1) + z*(2z+1), where x,y,z are nonnegative integers with x &lt;= y &lt;= z.
 * @author Gregory Morse
 */
public class A306383 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A306383() {
    super(0, 3, k -> k.multiply(k.multiply(2).add(1)));
  }
}
