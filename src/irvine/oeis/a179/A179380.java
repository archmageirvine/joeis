package irvine.oeis.a179;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.OrderedPartitionProfile;
import irvine.oeis.a074.A074664;
import java.util.Arrays;
import java.util.function.Function;

/**
 * A179380 Triangle T(n,k) read by rows: product of A074664(a_i) over all parts a_i of the k-th partition of n listed in Abramowitz and Stegun order, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A179380 extends OrderedPartitionProfile {

  private static Function<int[], Z> products() {
    final DirectSequence weights = DirectSequence.create(new A074664());
    return p -> Arrays.stream(p).mapToObj(weights::a).reduce(Z.ONE, Z::multiply);
  }

  /** Construct the sequence. */
  public A179380() {
    super(0, Comparators.ABRAHAM_STEGUN, false, products());
  }
}
