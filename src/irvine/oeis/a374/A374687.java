package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374687 Number of integer compositions of n whose leaders of strictly increasing runs are distinct.
 * @author Gregory Morse
 */
public class A374687 extends LambdaSequence {

  /** Construct the sequence. */
  public A374687() {
    super(0, new CompositionLeaderCounts((x, y) -> x < y, true)::count);
  }
}
