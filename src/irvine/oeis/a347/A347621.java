package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A347621 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) is the number of partitions of n^k into distinct parts.
 * @author Gregory Morse
 */
public class A347621 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A347621() {
    super(0, 0, 0, -1, (n, k) -> Functions.DISTINCT_PARTITIONS.z(Z.valueOf(n).pow(k)));
  }
}
