package irvine.oeis.a206;

import irvine.oeis.gf.WeightedPartitionProductSum;

/**
 * A206138 G.f.: A(x) = Sum_{n&gt;=0} x^(n*(n+1)/2) / Product_{k=1..n} (1-x^k)^k.
 * @author Gregory Morse
 */
public class A206138 extends WeightedPartitionProductSum {

  /** Construct the sequence. */
  public A206138() {
    super(0, false, true, false);
  }
}
