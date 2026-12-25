package irvine.oeis.a204;

import irvine.oeis.gf.WeightedPartitionProductSum;

/**
 * A204857 G.f.: Sum_{n&gt;=0} n!*x^(n*(n+1)/2) / Product_{k=1..n} (1 - (n-k+1)*x^k).
 * @author Gregory Morse
 */
public class A204857 extends WeightedPartitionProductSum {

  /** Construct the sequence. */
  public A204857() {
    super(0, true, false, true);
  }
}
