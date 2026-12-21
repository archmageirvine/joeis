package irvine.oeis.a179;

import irvine.math.Comparators;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A179318 Triangle T(n,k) read by rows: product of A000108(a_i - 1) over all parts a_i of the k-th partition of n listed in Abramowitz and Stegun order, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A179318 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A179318() {
    super(0, Comparators.ABRAHAM_STEGUN, false,
            p -> Arrays.stream(p).mapToObj(k -> Functions.CATALAN.z(k - 1)).reduce(Z.ONE, Z::multiply));
  }
}
