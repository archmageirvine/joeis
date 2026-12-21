package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374761 Number of integer compositions of n whose leaders of strictly decreasing runs are distinct.
 * @author Gregory Morse
 */
public class A374761 extends LambdaSequence {

  /** Construct the sequence. */
  public A374761() {
    super(0, new CompositionLeaderCounts((x, y) -> x > y, true)::count);
  }
}
