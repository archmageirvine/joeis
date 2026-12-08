package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A168019 Square array A(n,k) read by antidiagonals, in which row n lists the number of partitions of n into parts divisible by k+1.
 * divisible by k+1.
 * @author Gregory Morse
 */
public class A168019 extends LambdaArray {

  /** Construct the sequence. */
  public A168019() {
    super(0, 0, 0, 1, (n, k) -> term(n, k + 1L));
  }

  private static Z term(final long n, final long k) {
    return n % k == 0 ? Functions.PARTITIONS.z(n / k) : Z.ZERO;
  }
}
