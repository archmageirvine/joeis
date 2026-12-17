package irvine.oeis.a378;

import irvine.factor.util.DivisorPartitionCounts;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A378604 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A033630(i) = A033630(j) and A083206(i) = A083206(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A378604 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A378604() {
    super(1, new LambdaSequence(1, DivisorPartitionCounts::partitions), new LambdaSequence(1, DivisorPartitionCounts::equalPartitions));
  }
}
