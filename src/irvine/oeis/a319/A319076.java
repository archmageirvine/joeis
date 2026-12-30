package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A319076 Square array T(n,k) read by antidiagonal upwards in which column k lists the partial sums of the powers of the k-th prime, n &gt;= 0, k &gt;= 1.
 * @author Gregory Morse
 */
public class A319076 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A319076() {
    super(0, 0, 1, 1, (n, k) -> {
      final Z p = Functions.PRIME.z(k);
      return p.pow(n + 1L).subtract(1).divide(p.subtract(1));
    });
  }
}
