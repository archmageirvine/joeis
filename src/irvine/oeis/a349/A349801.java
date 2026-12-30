package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A349801 Number of integer partitions of n into three or more parts or into two equal parts.
 * @author Gregory Morse
 */
public class A349801 extends LambdaSequence {

  /** Construct the sequence. */
  public A349801() {
    super(0, n -> n == 0 ? Z.ZERO : Functions.PARTITIONS.z(n).subtract((n + 1L) / 2));
  }
}
