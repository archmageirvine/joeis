package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303428 Number of ways to write n as x*(3*x-2) + y*(3*y-2) + 3^u + 3^v, where x,y,u,v are integers with x &lt;= y and 0 &lt;= u &lt;= v.
 * @author Gregory Morse
 */
public class A303428 extends SymmetricSumRepresentations {

  // Enumerate the octagonal numbers at indices 0, 1, -1, 2, -2, ...
  private static Z octagonal(final Z k) {
    final Z x = k.isEven() ? k.divide2().negate() : k.add(1).divide2();
    return x.multiply(x.multiply(3).subtract(2));
  }

  /** Construct the sequence. */
  public A303428() {
    super(1, A303428::octagonal, Z.THREE::pow);
  }
}
