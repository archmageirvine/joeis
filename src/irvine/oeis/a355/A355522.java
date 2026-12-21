package irvine.oeis.a355;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A355522 Triangle read by rows where T(n,k) is the number of reversed integer partitions of n with maximal difference k, if singletons have maximal difference 0.
 * @author Gregory Morse
 */
public class A355522 extends LambdaTriangle {

  /** Construct the sequence. */
  public A355522() {
    super(2, 2, 0, (n, k) -> IntegerPartition.count(n, p -> {
      int max = 0;
      for (int i = 1; i < p.length; ++i) {
        max = Math.max(max, p[i - 1] - p[i]);
      }
      return max == k;
    }));
  }
}
