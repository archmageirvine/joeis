package irvine.oeis.a231;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SeparatedFiberCounts;

/**
 * A231807 Number of endofunctions on [n] with distinct cardinalities of the nonempty preimages.
 * @author Gregory Morse
 */
public class A231807 extends LambdaSequence {

  /** Construct the sequence. */
  public A231807() {
    super(0, new SeparatedFiberCounts(1)::a);
  }
}
