package irvine.oeis.a206;

import irvine.oeis.gf.WeightedPartitionProductSum;

/**
 * A206139 G.f.: A(x) = Sum_{n&gt;=0} x^(n*(n+1)/2) / Product_{k=1..n} (1-x^k)^(n-k+1).
 * @author Gregory Morse
 */
public class A206139 extends WeightedPartitionProductSum {

  /** Construct the sequence. */
  public A206139() {
    super(0, true, true, false);
  }
}
