package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A168016 Triangle T(n,k) read by rows in which row n list the number of partitions of n into parts divisible by k for k=n,n-1,...,1.
 * for k=n,n-1,...,1.
 * @author Gregory Morse
 */
public class A168016 extends LambdaTriangle {

  /** Construct the sequence. */
  public A168016() {
    super(1, 1, 1, (n, k) -> term(n, n - k + 1L));
  }

  private static Z term(final long n, final long k) {
    return n % k == 0 ? Functions.PARTITIONS.z(n / k) : Z.ZERO;
  }
}
