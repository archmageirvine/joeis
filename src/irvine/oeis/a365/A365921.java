package irvine.oeis.a365;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A365921 Triangle read by rows where T(n,k) is the number of integer partitions y of n such that k is the greatest member of {0..n} that is not the sum of any nonempty submultiset of y.
 * @author Gregory Morse
 */
public class A365921 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A365921() {
    super(0, false, (n, p) -> {
      int sum = 0;
      for (int i = p.length - 1; i >= 0; --i) {
        if (p[i] > sum + 1) {
          // The complement of the least missing sum is the largest missing sum.
          return n - sum - 1;
        }
        sum += p[i];
      }
      return 0;
    });
  }
}
