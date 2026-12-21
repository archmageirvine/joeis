package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374679 Number of integer compositions of n whose leaders of anti-runs are strictly increasing.
 * @author Gregory Morse
 */
public class A374679 extends LambdaSequence {

  /** Construct the sequence. */
  public A374679() {
    super(0, new CompositionLeaderCounts((x, y) -> !x.equals(y), (x, y) -> x < y)::count);
  }
}
