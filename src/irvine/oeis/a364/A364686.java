package irvine.oeis.a364;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A364686 a(n) is the number of parity self-conjugate partitions of n.
 * @author Gregory Morse
 */
public class A364686 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A364686() {
    super(1, true, p -> {
      final int[] q = IntegerPartition.dual(p);
      for (int k = 0; k < Math.max(p.length, q.length); ++k) {
        if ((((k < p.length ? p[k] : 0) ^ (k < q.length ? q[k] : 0)) & 1) != 0) {
          return false;
        }
      }
      return true;
    });
  }
}
