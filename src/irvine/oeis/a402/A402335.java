package irvine.oeis.a402;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A402335 G.f.: Sum_{k&gt;=1} x^k * Product_{j=k..4*k} (1 + x^j).
 * @author Gregory Morse
 */
public class A402335 extends LambdaSequence {

  /** Construct the sequence. */
  public A402335() {
    super(0, new PartitionExtremalPartCounts(1, 2, m -> 4L * m, false)::a);
  }
}
