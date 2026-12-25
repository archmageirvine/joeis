package irvine.oeis.a204;

import irvine.oeis.gf.WeightedPartitionProductSum;

/**
 * A204855 G.f.: Sum_{n&gt;=0} x^(n*(n+1)/2) / Product_{k=1..n} (1 - (n-k+1)*x^k).
 * @author Gregory Morse
 */
public class A204855 extends WeightedPartitionProductSum {

  /** Construct the sequence. */
  public A204855() {
    super(0, true, false, false);
  }
}
