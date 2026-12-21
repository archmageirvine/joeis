package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374518 Number of integer compositions of n whose leaders of anti-runs are distinct.
 * @author Gregory Morse
 */
public class A374518 extends LambdaSequence {

  /** Construct the sequence. */
  public A374518() {
    super(0, new CompositionLeaderCounts((x, y) -> !x.equals(y), true)::count);
  }
}
