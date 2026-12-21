package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374640 Number of integer compositions of n whose leaders of maximal anti-runs are not identical.
 * @author Gregory Morse
 */
public class A374640 extends LambdaSequence {

  /** Construct the sequence. */
  public A374640() {
    super(0, new CompositionLeaderCounts((x, y) -> !x.equals(y), Integer::equals)::complement);
  }
}
