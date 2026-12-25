package irvine.oeis.a193;

import irvine.oeis.partition.WeightedPartitionSeries;

/**
 * A193188 G.f.: A(x) = Sum_{n&gt;=0} x^n / Product_{k=1..n} (1 - 2^(n-k)*x^k).
 * @author Gregory Morse
 */
public class A193188 extends WeightedPartitionSeries {
  /** Construct the sequence. */
  public A193188() {
    super(2);
  }
}
