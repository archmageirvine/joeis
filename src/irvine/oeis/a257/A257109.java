package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A257109 Number of ways to write n = 3*x^2 + y^2 + z^2, where x,y,z are nonnegative integers with gcd(3,x) = 1 and y &lt;= z.
 * @author Gregory Morse
 */
public class A257109 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A257109() {
    super(0,
      2,
      Z::square,
      k -> k.add(k.divide2()).add(1).square().multiply(3));
  }
}
