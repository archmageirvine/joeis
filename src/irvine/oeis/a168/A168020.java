package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A168020 Square array read by antidiagonals in which row n lists the number of partitions of n into parts divisible by k.
 * divisible by k.
 * @author Gregory Morse
 */
public class A168020 extends LambdaArray {

  /** Construct the sequence. */
  public A168020() {
    super(1, 0, 0, 1, (n, k) -> term(n + 1L, k + 1L));
  }

  private static Z term(final long n, final long k) {
    return n % k == 0 ? Functions.PARTITIONS.z(n / k) : Z.ZERO;
  }
}
