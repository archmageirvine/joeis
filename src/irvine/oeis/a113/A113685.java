package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A113685 Triangular array read by rows: T(n,k) is the number of partitions of n in which sum of odd parts is k, for k=0,1,...,n; n&gt;=0.
 * @author Gregory Morse
 */
public class A113685 extends LambdaTriangle {

  /** Construct the sequence. */
  public A113685() {
    super(0, (n, k) -> ((n - k) & 1) == 0
      ? Functions.PARTITIONS.z((n - k) / 2).multiply(Functions.DISTINCT_PARTITIONS.z(k))
      : Z.ZERO);
  }
}
