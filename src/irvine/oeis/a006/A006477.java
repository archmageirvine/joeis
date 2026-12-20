package irvine.oeis.a006;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A006477 Number of partitions of n with at least 1 odd and 1 even part.
 * @author Sean A. Irvine
 */
public class A006477 extends LambdaSequence {

  /** Construct the sequence. */
  public A006477() {
    super(0, n -> n == 0 ? Z.ZERO : Functions.PARTITIONS.z(n).subtract(Functions.DISTINCT_PARTITIONS.z(n)).subtract((n & 1) == 0 ? Functions.PARTITIONS.z(n / 2) : Z.ZERO));
  }
}
