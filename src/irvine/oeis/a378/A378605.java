package irvine.oeis.a378;

import irvine.factor.util.DivisorPartitionCounts;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001065;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A378605 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A001065(i) = A001065(j) and A033630(i) = A033630(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A378605 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A378605() {
    super(1, new A001065(), new LambdaSequence(1, DivisorPartitionCounts::partitions));
  }
}
