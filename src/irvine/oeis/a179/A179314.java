package irvine.oeis.a179;

import irvine.math.Comparators;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;
import java.util.function.IntFunction;

/**
 * A179314 Triangle T(n,k) read by rows: number of unordered twice partitions derived from the k-th partition of n listed in Abramowitz and Stegun order, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A179314 extends OrderedPartitionProfile {

  static Z multisets(final int[] p, final IntFunction<Z> weight) {
    Z result = Z.ONE;
    int k = 0;
    while (k < p.length) {
      int j = k + 1;
      while (j < p.length && p[j] == p[k]) {
        ++j;
      }
      result = result.multiply(Binomial.binomial(weight.apply(p[k]).add(j - k - 1), j - k));
      k = j;
    }
    return result;
  }

  /** Construct the sequence. */
  public A179314() {
    super(0, Comparators.ABRAHAM_STEGUN, false, p -> multisets(p, Functions.PARTITIONS::z));
  }
}
