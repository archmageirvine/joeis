package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374517 Number of integer compositions of n whose leaders of anti-runs are identical.
 * @author Gregory Morse
 */
public class A374517 extends LambdaSequence {

  /** Construct the sequence. */
  public A374517() {
    super(0, new CompositionLeaderCounts((x, y) -> !x.equals(y), Integer::equals)::count);
  }
}
