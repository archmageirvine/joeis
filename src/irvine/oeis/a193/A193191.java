package irvine.oeis.a193;

import irvine.oeis.partition.WeightedPartitionSeries;

/**
 * A193191 G.f.: A(x) = Sum_{n&gt;=0} x^n / Product_{k=1..n} (1 - 5^(n-k)*x^k).
 * @author Gregory Morse
 */
public class A193191 extends WeightedPartitionSeries {
  /** Construct the sequence. */
  public A193191() {
    super(5);
  }
}
