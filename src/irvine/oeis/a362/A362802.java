package irvine.oeis.a362;

import irvine.oeis.DivisorMeanPartitions;
import irvine.oeis.LambdaSequence;

/**
 * A362802 a(n) is the number of ways in which the set of divisors of n can be partitioned into disjoint parts, all of length &gt; 1 and with integer harmonic mean.
 * @author Gregory Morse
 */
public class A362802 extends LambdaSequence {

  /** Construct the sequence. */
  public A362802() {
    super(1, DivisorMeanPartitions::harmonicPartitions);
  }
}
