package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A168021 Triangle T(n,k) read by rows in which row n lists the number of partitions of n into parts divisible by k.
 * k.
 * @author Gregory Morse
 */
public class A168021 extends LambdaTriangle {

  /** Construct the sequence. */
  public A168021() {
    super(1, 1, 1, (n, k) -> term(n, k));
  }

  private static Z term(final long n, final long k) {
    return n % k == 0 ? Functions.PARTITIONS.z(n / k) : Z.ZERO;
  }
}
