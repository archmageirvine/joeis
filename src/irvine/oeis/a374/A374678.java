package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374678 Number of integer compositions of n whose leaders of maximal anti-runs are not distinct.
 * @author Gregory Morse
 */
public class A374678 extends LambdaSequence {

  /** Construct the sequence. */
  public A374678() {
    super(0, new CompositionLeaderCounts((x, y) -> !x.equals(y), true)::complement);
  }
}
