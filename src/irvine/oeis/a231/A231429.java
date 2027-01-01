package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A231429 Number of partitions of 2n into distinct parts &lt; n.
 * @author Gregory Morse
 */
public class A231429 extends LambdaSequence {

  /** Construct the sequence. */
  public A231429() {
    super(0, n -> n == 0 ? Z.ONE : Functions.DISTINCT_PARTITIONS.z(2 * n).subtract(Integers.SINGLETON.sum(0, n, k -> Functions.DISTINCT_PARTITIONS.z(k))).add(1));
  }
}
