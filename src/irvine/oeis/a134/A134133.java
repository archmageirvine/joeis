package irvine.oeis.a134;

import irvine.math.Comparators;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A134133 Triangle T(n,k) read by rows: product of the factorials of the parts of the k-th partition of n listed in Abramowitz and Stegun order, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A134133 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A134133() {
    super(0, Comparators.ABRAHAM_STEGUN, false,
            p -> Arrays.stream(p).mapToObj(Functions.FACTORIAL::z).reduce(Z.ONE, Z::multiply));
  }
}
