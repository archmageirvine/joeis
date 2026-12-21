package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A262785 Number of ordered ways to write n as x^2 + y^2 + p*(p+d)/2, where 0 &lt;= x &lt;= y, d is 1 or -1, and p is prime.
 * @author Gregory Morse
 */
public class A262785 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A262785() {
    super(1, 2, Z::square, k -> Functions.TRIANGULAR.z(Functions.PRIME.z(k.divide2().add(1)).subtract(k.isEven() ? 1 : 0)));
  }
}
