package irvine.oeis.a193;

import irvine.oeis.partition.WeightedPartitionSeries;

/**
 * A193190 G.f.: A(x) = Sum_{n&gt;=0} x^n / Product_{k=1..n} (1 - 4^(n-k)*x^k).
 * @author Gregory Morse
 */
public class A193190 extends WeightedPartitionSeries {
  /** Construct the sequence. */
  public A193190() {
    super(4);
  }
}
