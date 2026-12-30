package irvine.oeis.a384;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A384426 Expansion of Sum_{k&gt;=1} x^k * Product_{j=k..2*k} (1 + x^j).
 * @author Gregory Morse
 */
public class A384426 extends LambdaSequence {

  /** Construct the sequence. */
  public A384426() {
    super(0, new PartitionExtremalPartCounts(1, 2, m -> 2L * m, false)::a);
  }
}
