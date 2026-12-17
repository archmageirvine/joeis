package irvine.oeis.a256;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A256132 Number of ways to write n as w*(3w+1)/2 + x*(3x-1)/2 + y*(3y-1)/2 + z*(3z-1)/2, where w,x,y,z are nonnegative integers with x &lt;= y &lt;= z.
 * @author Gregory Morse
 */
public class A256132 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A256132() {
    super(0, 3, k -> k.multiply(k.multiply(3).subtract(1)).divide(2), k -> k.multiply(k.multiply(3).add(1)).divide(2));
  }
}
