package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A130069 Primes by columns, interspersed with (k-1) zeros.
 * @author Gregory Morse
 */
public class A130069 extends LambdaTriangle {

  /** Construct the sequence. */
  public A130069() {
    super(1, 1, 1, (n, k) -> n % k == 0 ? Functions.PRIME.z(n / k) : Z.ZERO);
  }
}
