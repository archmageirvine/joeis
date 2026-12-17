package irvine.oeis.a378;

import irvine.factor.util.DivisorPartitionCounts;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A378601 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(i) = A046523(j) and A083206(i) = A083206(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A378601 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A378601() {
    super(1, new A046523(), new LambdaSequence(1, DivisorPartitionCounts::equalPartitions));
  }
}
