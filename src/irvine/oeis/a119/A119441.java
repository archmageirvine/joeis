package irvine.oeis.a119;

import irvine.math.Comparators;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A119441 Triangle T(n,k) read by rows: product of A000041(a_i) over all parts a_i of the k-th partition of n listed in Abramowitz and Stegun order, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A119441 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A119441() {
    super(1, Comparators.ABRAHAM_STEGUN, false,
            p -> Arrays.stream(p).mapToObj(Functions.PARTITIONS::z).reduce(Z.ONE, Z::multiply));
  }
}
