package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374632 Number of integer compositions of n whose leaders of weakly increasing runs are distinct.
 * @author Gregory Morse
 */
public class A374632 extends LambdaSequence {

  /** Construct the sequence. */
  public A374632() {
    super(0, new CompositionLeaderCounts((x, y) -> x <= y, true)::count);
  }
}
