package irvine.oeis.a348;

import irvine.oeis.DivisorMeanPartitions.Mean;
import irvine.oeis.DivisorMeanPartitions.Records;

/**
 * A348714 Numbers whose divisors can be partitioned into two disjoint sets with equal arithmetic mean in a record number of ways.
 * @author Gregory Morse
 */
public class A348714 extends Records {

  /** Construct the sequence. */
  public A348714() {
    super(Mean.EQUAL);
  }
}
