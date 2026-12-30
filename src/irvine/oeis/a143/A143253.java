package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A143253 Irregular triangle by rows, squares mod primes; 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143253 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A143253() {
    super(1, 1, 1, 1, n -> Functions.PRIME.i(n) - 1, (n, k) -> Z.valueOf(k).square().mod(Functions.PRIME.z(n)));
  }
}
