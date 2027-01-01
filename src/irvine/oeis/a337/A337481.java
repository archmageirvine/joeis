package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A337481 Number of compositions of n that are neither strictly increasing nor strictly decreasing.
 * @author Gregory Morse
 */
public class A337481 extends LambdaSequence {

  /** Construct the sequence. */
  public A337481() {
    super(0, n -> n == 0 ? Z.ZERO : Z.ONE.shiftLeft(n - 1).add(1).subtract(Functions.DISTINCT_PARTITIONS.z(n)).subtract(Functions.DISTINCT_PARTITIONS.z(n)));
  }
}
