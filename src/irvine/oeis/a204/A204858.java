package irvine.oeis.a204;

import irvine.oeis.gf.WeightedPartitionProductSum;

/**
 * A204858 G.f.: Sum_{n&gt;=0} n! * x^(n*(n+1)/2) / Product_{k=1..n} (1 - k*x^k).
 * @author Gregory Morse
 */
public class A204858 extends WeightedPartitionProductSum {

  /** Construct the sequence. */
  public A204858() {
    super(0, false, false, true);
  }
}
